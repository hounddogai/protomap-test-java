package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementManifestViews {
    private BankStatementManifestViews() {}

    public static BankStatementManifestView toBankStatementManifestView(BankStatementManifest item) {
        return new BankStatementManifestView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementManifestView> toBankStatementManifestViews(List<BankStatementManifest> items) {
        List<BankStatementManifestView> views = new ArrayList<>();
        for (BankStatementManifest item : items) {
            views.add(toBankStatementManifestView(item));
        }
        return views;
    }

    public static double sumBankStatementManifestView(BankStatementManifestView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedCost + parsedThreshold + parsedMargin;
    }
}
