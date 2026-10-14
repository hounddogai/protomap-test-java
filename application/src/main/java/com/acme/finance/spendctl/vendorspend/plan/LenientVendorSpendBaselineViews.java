package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientVendorSpendBaselineViews {
    private LenientVendorSpendBaselineViews() {}

    public static LenientVendorSpendBaselineView toLenientVendorSpendBaselineView(LenientVendorSpendBaseline item) {
        return new LenientVendorSpendBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getNotes(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getExternalRef(), 80),
                Integer.toString(item.getRetries()),
                item.getSegment(),
                Integer.toString(item.getUpdatedAt()),
                item.getEntityCode(),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientVendorSpendBaselineView> toLenientVendorSpendBaselineViews(List<LenientVendorSpendBaseline> items) {
        List<LenientVendorSpendBaselineView> views = new ArrayList<>();
        for (LenientVendorSpendBaseline item : items) {
            views.add(toLenientVendorSpendBaselineView(item));
        }
        return views;
    }

    public static double sumLenientVendorSpendBaselineView(LenientVendorSpendBaselineView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedInterestRate + (double) parsedRetries + (double) parsedUpdatedAt;
    }
}
