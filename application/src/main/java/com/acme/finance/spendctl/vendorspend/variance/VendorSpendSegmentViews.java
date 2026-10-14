package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendSegmentViews {
    private VendorSpendSegmentViews() {}

    public static VendorSpendSegmentView toVendorSpendSegmentView(VendorSpendSegment item) {
        return new VendorSpendSegmentView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getContactEmail(), 80),
                item.getCountry(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendSegmentView> toVendorSpendSegmentViews(List<VendorSpendSegment> items) {
        List<VendorSpendSegmentView> views = new ArrayList<>();
        for (VendorSpendSegment item : items) {
            views.add(toVendorSpendSegmentView(item));
        }
        return views;
    }

    public static double sumVendorSpendSegmentView(VendorSpendSegmentView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedCeiling + (double) parsedBatchSize + (double) parsedAttempts;
    }
}
