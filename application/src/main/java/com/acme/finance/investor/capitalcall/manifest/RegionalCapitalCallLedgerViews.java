package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCapitalCallLedgerViews {
    private RegionalCapitalCallLedgerViews() {}

    public static RegionalCapitalCallLedgerView toRegionalCapitalCallLedgerView(RegionalCapitalCallLedger item) {
        return new RegionalCapitalCallLedgerView(
                item.getCode(),
                item.getTitle(),
                item.getReviewer(),
                item.getGlAccount(),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCapitalCallLedgerView> toRegionalCapitalCallLedgerViews(List<RegionalCapitalCallLedger> items) {
        List<RegionalCapitalCallLedgerView> views = new ArrayList<>();
        for (RegionalCapitalCallLedger item : items) {
            views.add(toRegionalCapitalCallLedgerView(item));
        }
        return views;
    }

    public static double sumRegionalCapitalCallLedgerView(RegionalCapitalCallLedgerView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
