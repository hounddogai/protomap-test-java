package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseLedgerViews {
    private LeaseLedgerViews() {}

    public static LeaseLedgerView toLeaseLedgerView(LeaseLedger item) {
        return new LeaseLedgerView(
                item.getCode(),
                item.getName(),
                item.getLedgerCode(),
                item.getUnit(),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseLedgerView> toLeaseLedgerViews(List<LeaseLedger> items) {
        List<LeaseLedgerView> views = new ArrayList<>();
        for (LeaseLedger item : items) {
            views.add(toLeaseLedgerView(item));
        }
        return views;
    }

    public static double sumLeaseLedgerView(LeaseLedgerView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedUpdatedAt;
    }
}
