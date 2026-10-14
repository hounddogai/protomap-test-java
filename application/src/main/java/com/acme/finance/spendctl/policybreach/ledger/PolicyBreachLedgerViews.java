package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachLedgerViews {
    private PolicyBreachLedgerViews() {}

    public static PolicyBreachLedgerView toPolicyBreachLedgerView(PolicyBreachLedger item) {
        return new PolicyBreachLedgerView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachLedgerView> toPolicyBreachLedgerViews(List<PolicyBreachLedger> items) {
        List<PolicyBreachLedgerView> views = new ArrayList<>();
        for (PolicyBreachLedger item : items) {
            views.add(toPolicyBreachLedgerView(item));
        }
        return views;
    }

    public static double sumPolicyBreachLedgerView(PolicyBreachLedgerView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedScore = Double.parseDouble(view.score());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedBookingDate + parsedScore + parsedDiscount;
    }
}
