package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedBankStatementMetricViews {
    private BatchedBankStatementMetricViews() {}

    public static BatchedBankStatementMetricView toBatchedBankStatementMetricView(BatchedBankStatementMetric item) {
        return new BatchedBankStatementMetricView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getUnit(), 120),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getSource(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedBankStatementMetricView> toBatchedBankStatementMetricViews(List<BatchedBankStatementMetric> items) {
        List<BatchedBankStatementMetricView> views = new ArrayList<>();
        for (BatchedBankStatementMetric item : items) {
            views.add(toBatchedBankStatementMetricView(item));
        }
        return views;
    }

    public static double sumBatchedBankStatementMetricView(BatchedBankStatementMetricView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
