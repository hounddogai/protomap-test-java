package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementBaselineViews {
    private BankStatementBaselineViews() {}

    public static BankStatementBaselineView toBankStatementBaselineView(BankStatementBaseline item) {
        return new BankStatementBaselineView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getReviewer(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementBaselineView> toBankStatementBaselineViews(List<BankStatementBaseline> items) {
        List<BankStatementBaselineView> views = new ArrayList<>();
        for (BankStatementBaseline item : items) {
            views.add(toBankStatementBaselineView(item));
        }
        return views;
    }

    public static double sumBankStatementBaselineView(BankStatementBaselineView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedTaxRate + (double) parsedUpdatedAt + (double) parsedAttempts;
    }
}
