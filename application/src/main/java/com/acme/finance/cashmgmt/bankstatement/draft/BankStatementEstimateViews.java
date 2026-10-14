package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementEstimateViews {
    private BankStatementEstimateViews() {}

    public static BankStatementEstimateView toBankStatementEstimateView(BankStatementEstimate item) {
        return new BankStatementEstimateView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementEstimateView> toBankStatementEstimateViews(List<BankStatementEstimate> items) {
        List<BankStatementEstimateView> views = new ArrayList<>();
        for (BankStatementEstimate item : items) {
            views.add(toBankStatementEstimateView(item));
        }
        return views;
    }

    public static double sumBankStatementEstimateView(BankStatementEstimateView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedCeiling + parsedMargin + parsedMinimum;
    }
}
