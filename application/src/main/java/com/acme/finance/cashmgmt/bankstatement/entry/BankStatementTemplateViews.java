package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementTemplateViews {
    private BankStatementTemplateViews() {}

    public static BankStatementTemplateView toBankStatementTemplateView(BankStatementTemplate item) {
        return new BankStatementTemplateView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getDescription(), 80),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementTemplateView> toBankStatementTemplateViews(List<BankStatementTemplate> items) {
        List<BankStatementTemplateView> views = new ArrayList<>();
        for (BankStatementTemplate item : items) {
            views.add(toBankStatementTemplateView(item));
        }
        return views;
    }

    public static double sumBankStatementTemplateView(BankStatementTemplateView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedBatchSize + parsedAmount + (double) parsedExpiresAt;
    }
}
