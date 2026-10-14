package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("code-292", "label-90");
        BatchedCreditLineAuditView view = BatchedCreditLineAuditViews.toBatchedCreditLineAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCreditLineAuditViews.toBatchedCreditLineAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
