package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementBatchViews {
    private BankStatementBatchViews() {}

    public static BankStatementBatchView toBankStatementBatchView(BankStatementBatch item) {
        return new BankStatementBatchView(
                item.getCode(),
                item.getLabel(),
                item.getOwnerId(),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementBatchView> toBankStatementBatchViews(List<BankStatementBatch> items) {
        List<BankStatementBatchView> views = new ArrayList<>();
        for (BankStatementBatch item : items) {
            views.add(toBankStatementBatchView(item));
        }
        return views;
    }

    public static double sumBankStatementBatchView(BankStatementBatchView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedCost + parsedAmount;
    }
}
