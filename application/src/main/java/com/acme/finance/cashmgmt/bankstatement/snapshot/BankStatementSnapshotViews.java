package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementSnapshotViews {
    private BankStatementSnapshotViews() {}

    public static BankStatementSnapshotView toBankStatementSnapshotView(BankStatementSnapshot item) {
        return new BankStatementSnapshotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getEntityCode(), 120),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementSnapshotView> toBankStatementSnapshotViews(List<BankStatementSnapshot> items) {
        List<BankStatementSnapshotView> views = new ArrayList<>();
        for (BankStatementSnapshot item : items) {
            views.add(toBankStatementSnapshotView(item));
        }
        return views;
    }

    public static double sumBankStatementSnapshotView(BankStatementSnapshotView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return parsedTaxRate + (double) parsedPriority + (double) parsedExpiresAt;
    }
}
