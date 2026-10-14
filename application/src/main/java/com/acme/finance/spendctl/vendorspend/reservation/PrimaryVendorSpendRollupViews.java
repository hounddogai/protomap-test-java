package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryVendorSpendRollupViews {
    private PrimaryVendorSpendRollupViews() {}

    public static PrimaryVendorSpendRollupView toPrimaryVendorSpendRollupView(PrimaryVendorSpendRollup item) {
        return new PrimaryVendorSpendRollupView(
                item.getCode(),
                item.getLabel(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getExternalRef(),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryVendorSpendRollupView> toPrimaryVendorSpendRollupViews(List<PrimaryVendorSpendRollup> items) {
        List<PrimaryVendorSpendRollupView> views = new ArrayList<>();
        for (PrimaryVendorSpendRollup item : items) {
            views.add(toPrimaryVendorSpendRollupView(item));
        }
        return views;
    }

    public static double sumPrimaryVendorSpendRollupView(PrimaryVendorSpendRollupView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedMaximum + parsedBudget;
    }
}
