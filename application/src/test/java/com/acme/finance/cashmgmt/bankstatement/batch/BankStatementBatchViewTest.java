package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementBatch item = BankStatementBatches.newBankStatementBatch("code-652", "label-554");
        BankStatementBatchView view = BankStatementBatchViews.toBankStatementBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementBatchViews.toBankStatementBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
