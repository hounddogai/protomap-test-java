package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("code-253", "title-759");
        BankStatementSnapshotView view = BankStatementSnapshotViews.toBankStatementSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementSnapshotViews.toBankStatementSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
