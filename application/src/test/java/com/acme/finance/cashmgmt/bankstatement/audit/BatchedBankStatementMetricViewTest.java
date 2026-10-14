package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedBankStatementMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedBankStatementMetric item = BatchedBankStatementMetrics.newBatchedBankStatementMetric("code-650", "name-823");
        BatchedBankStatementMetricView view = BatchedBankStatementMetricViews.toBatchedBankStatementMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedBankStatementMetricViews.toBatchedBankStatementMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
