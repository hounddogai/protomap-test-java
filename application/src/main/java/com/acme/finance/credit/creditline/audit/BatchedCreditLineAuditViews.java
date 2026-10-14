package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCreditLineAuditViews {
    private BatchedCreditLineAuditViews() {}

    public static BatchedCreditLineAuditView toBatchedCreditLineAuditView(BatchedCreditLineAudit item) {
        return new BatchedCreditLineAuditView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getPhone(), 120),
                item.getExternalRef(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCreditLineAuditView> toBatchedCreditLineAuditViews(List<BatchedCreditLineAudit> items) {
        List<BatchedCreditLineAuditView> views = new ArrayList<>();
        for (BatchedCreditLineAudit item : items) {
            views.add(toBatchedCreditLineAuditView(item));
        }
        return views;
    }

    public static double sumBatchedCreditLineAuditView(BatchedCreditLineAuditView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedDiscount + parsedCost + (double) parsedRetries;
    }
}
