package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalNexusLedgerViews {
    private GlobalNexusLedgerViews() {}

    public static GlobalNexusLedgerView toGlobalNexusLedgerView(GlobalNexusLedger item) {
        return new GlobalNexusLedgerView(
                item.getCode(),
                item.getTitle(),
                item.getSummary(),
                item.getCostCenter(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getTenorDays()),
                item.getOwnerId(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalNexusLedgerView> toGlobalNexusLedgerViews(List<GlobalNexusLedger> items) {
        List<GlobalNexusLedgerView> views = new ArrayList<>();
        for (GlobalNexusLedger item : items) {
            views.add(toGlobalNexusLedgerView(item));
        }
        return views;
    }

    public static double sumGlobalNexusLedgerView(GlobalNexusLedgerView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedExpiresAt + (double) parsedTenorDays;
    }
}
