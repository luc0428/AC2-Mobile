package com.example.ac2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;


import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private EditText edtNome, edtAtividade;
    private RecyclerView recyclerTreinos;
    private List<Treino> listaTreinos = new ArrayList<>();
    private TreinoAdapter adapter;
    private che
    private Treino treinoEditando = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = FirebaseFirestore.getInstance();

        edtNome = findViewById(R.id.Nome);
        edtAtividade = findViewById(R.id.Atividade);
        recyclerTreinos = findViewById(R.id.recyclerTreinos);
        recyclerTreinos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TreinoAdapter(listaTreinos);
        recyclerTreinos.setAdapter(adapter);

        findViewById(R.id.btnSalvar).setOnClickListener(v -> salvarTreino());

        carregarTreinos();

        private void salvarTreino() {
            String nome = edtNome.getText().toString();
            String ativdade = edtAtividade.getText().toString();
            Boolean concluido  = chk

            if (treinoEditando == null) {
                // Criar novo
                Treino treino = new Treino(null, nome, ativdade, concluido, duracao, intensidade, data);
                db.collection("treinos")
                        .add(treino)
                        .addOnSuccessListener(doc -> {
                            treino.setId(doc.getId());
                            Toast.makeText(this, "treino salvo!", Toast.LENGTH_SHORT).show();
                            limparCampos();
                            carregarTreinos();
                        });
            } else {
                // Atualizar existente
                Editando.setNome(nome);
                treinoEditando.setAtividade(atividade);

                db.collection("treinos").document(treinoEditando.getId())
                        .set(treinoEditando)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(this, "treino atualizado!", Toast.LENGTH_SHORT).show();
                            limparCampos();
                            carregarTreinos();
                        });
            }
        }

        private void limparCampos() {
            edtNome.setText("");
            edtAtividade.setText("");
            Editando = null;
            ((Button) findViewById(R.id.btnSalvar)).setText("Salvar Produto");
        }

        private void carregarTreinos() {
            db.collection("treinos")
                    .get()
                    .addOnSuccessListener(query -> {
                        listaTreinos.clear();
                        for (QueryDocumentSnapshot doc : query) {
                            Treino t = doc.toObject(Treino.class);
                            t.setId(doc.getId());
                            listaTreinos.add(t);
                        }
                        adapter.notifyDataSetChanged();
                    });

            adapter.setOnItemClickListener(treino -> {
                edtNome.setText(treino.getNome());
                edtAtividade.setText(String.valueOf(treino.getAtividade()));
                treinoEditando = treino;
                ((Button) findViewById(R.id.btnSalvar)).setText("Atualizar Treino");
            });
            public void deletarTreino(String id) {
                db.collection("treinos").document(id)
                        .delete()
                        .addOnSuccessListener(aVoid -> carregarTreinos());
            }

            public void atualizarTreino(Treino treino) {
                db.collection("treino").document(treino.getId())
                        .set(treino)
                        .addOnSuccessListener(aVoid -> carregarTreinos());
            }



        }
    }
}