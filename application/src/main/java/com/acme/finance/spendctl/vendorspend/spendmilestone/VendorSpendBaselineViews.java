package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendBaselineViews {
    private VendorSpendBaselineViews() {}

    public static VendorSpendBaselineView toVendorSpendBaselineView(VendorSpendBaseline item) {
        return new VendorSpendBaselineView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCapacity()),
                item.getCounterparty(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getEntityCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendBaselineView> toVendorSpendBaselineViews(List<VendorSpendBaseline> items) {
        List<VendorSpendBaselineView> views = new ArrayList<>();
        for (VendorSpendBaseline item : items) {
            views.add(toVendorSpendBaselineView(item));
        }
        return views;
    }

    public static double sumVendorSpendBaselineView(VendorSpendBaselineView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedQuantity + parsedInterestRate + parsedScore;
    }
}
