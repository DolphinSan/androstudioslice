package com.example.slicinguitypeshit;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupClickListeners();
    }

    private void setupClickListeners() {
        // Setup click listeners for OVO Cash action buttons
        setupTopUpButton();
        setupTransferButton();
        setupTarikTunaiButton();
        setupHistoryButton();

        // Setup click listeners for menu items
        setupMenuClickListeners();

        // Setup upgrade banner click
        setupUpgradeButton();
    }

    private void setupTopUpButton() {
        LinearLayout topUpLayout = findViewById(R.id.top_up_layout);
        if (topUpLayout != null) {
            topUpLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showToast("Top Up clicked");
                    // Intent ke TopUpActivity
                    // startActivity(new Intent(MainActivity.this, TopUpActivity.class));
                }
            });
        }
    }

    private void setupTransferButton() {
        LinearLayout transferLayout = findViewById(R.id.transfer_layout);
        if (transferLayout != null) {
            transferLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showToast("Transfer clicked");
                    // Intent ke TransferActivity
                    // startActivity(new Intent(MainActivity.this, TransferActivity.class));
                }
            });
        }
    }

    private void setupTarikTunaiButton() {
        LinearLayout tarikTunaiLayout = findViewById(R.id.tarik_tunai_layout);
        if (tarikTunaiLayout != null) {
            tarikTunaiLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showToast("Tarik Tunai clicked");
                    // Intent ke TarikTunaiActivity
                    // startActivity(new Intent(MainActivity.this, TarikTunaiActivity.class));
                }
            });
        }
    }

    private void setupHistoryButton() {
        LinearLayout historyLayout = findViewById(R.id.history_layout);
        if (historyLayout != null) {
            historyLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showToast("History clicked");
                    // Intent ke HistoryActivity
                    // startActivity(new Intent(MainActivity.this, HistoryActivity.class));
                }
            });
        }
    }

    private void setupMenuClickListeners() {
        // Nabung by Superbank
        setupMenuItemClick("Nabung by Superbank", new Runnable() {
            @Override
            public void run() {
                showToast("Nabung by Superbank clicked");
            }
        });

        // Pinjaman
        setupMenuItemClick("Pinjaman", new Runnable() {
            @Override
            public void run() {
                showToast("Pinjaman clicked");
            }
        });

        // Uang Elektronik
        setupMenuItemClick("Uang Elektronik", new Runnable() {
            @Override
            public void run() {
                showToast("Uang Elektronik clicked");
            }
        });

        // Angsuran Kredit
        setupMenuItemClick("Angsuran Kredit", new Runnable() {
            @Override
            public void run() {
                showToast("Angsuran Kredit clicked");
            }
        });

        // Pulsa/Paket Data
        setupMenuItemClick("Pulsa/Paket Data", new Runnable() {
            @Override
            public void run() {
                showToast("Pulsa/Paket Data clicked");
            }
        });

        // PLN
        setupMenuItemClick("PLN", new Runnable() {
            @Override
            public void run() {
                showToast("PLN clicked");
            }
        });

        // Air PDAM
        setupMenuItemClick("Air PDAM", new Runnable() {
            @Override
            public void run() {
                showToast("Air PDAM clicked");
            }
        });

        // Internet & TV Kabel
        setupMenuItemClick("Internet & TV Kabel", new Runnable() {
            @Override
            public void run() {
                showToast("Internet & TV Kabel clicked");
            }
        });
    }

    private void setupMenuItemClick(String menuName, Runnable action) {
        // Generic method untuk setup menu item clicks
        // Implementasi bisa disesuaikan berdasarkan ID yang spesifik
        // Untuk saat ini menggunakan toast sebagai contoh
    }

    private void setupUpgradeButton() {
        // Setup upgrade banner click
        View upgradeButton = findViewById(R.id.upgrade_button);
        if (upgradeButton != null) {
            upgradeButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showToast("Upgrade to OVO Premier");
                    // Intent ke UpgradeActivity
                    // startActivity(new Intent(MainActivity.this, UpgradeActivity.class));
                }
            });
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    // Method untuk update balance (bisa dipanggil dari API)
    public void updateBalance(String newBalance) {
        // TextView balanceTextView = findViewById(R.id.balance_text);
        // if (balanceTextView != null) {
        //     balanceTextView.setText(newBalance);
        // }
    }

    // Method untuk update points (bisa dipanggil dari API)
    public void updatePoints(String newPoints) {
        // TextView pointsTextView = findViewById(R.id.points_text);
        // if (pointsTextView != null) {
        //     pointsTextView.setText(newPoints + " Points");
        // }
    }
}