package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingBankStatementEntryViews {
    private PendingBankStatementEntryViews() {}

    public static PendingBankStatementEntryView toPendingBankStatementEntryView(PendingBankStatementEntry item) {
        return new PendingBankStatementEntryView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getLabel(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingBankStatementEntryView> toPendingBankStatementEntryViews(List<PendingBankStatementEntry> items) {
        List<PendingBankStatementEntryView> views = new ArrayList<>();
        for (PendingBankStatementEntry item : items) {
            views.add(toPendingBankStatementEntryView(item));
        }
        return views;
    }

    public static double sumPendingBankStatementEntryView(PendingBankStatementEntryView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}
