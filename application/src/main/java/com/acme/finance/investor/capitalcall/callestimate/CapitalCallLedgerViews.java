package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallLedgerViews {
    private CapitalCallLedgerViews() {}

    public static CapitalCallLedgerView toCapitalCallLedgerView(CapitalCallLedger item) {
        return new CapitalCallLedgerView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallLedgerView> toCapitalCallLedgerViews(List<CapitalCallLedger> items) {
        List<CapitalCallLedgerView> views = new ArrayList<>();
        for (CapitalCallLedger item : items) {
            views.add(toCapitalCallLedgerView(item));
        }
        return views;
    }

    public static double sumCapitalCallLedgerView(CapitalCallLedgerView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedCost + parsedPrincipal + parsedBudget;
    }
}
