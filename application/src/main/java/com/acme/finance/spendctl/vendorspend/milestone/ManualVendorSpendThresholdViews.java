package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualVendorSpendThresholdViews {
    private ManualVendorSpendThresholdViews() {}

    public static ManualVendorSpendThresholdView toManualVendorSpendThresholdView(ManualVendorSpendThreshold item) {
        return new ManualVendorSpendThresholdView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Text.truncate(item.getOwnerId(), 80),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getCostCenter(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualVendorSpendThresholdView> toManualVendorSpendThresholdViews(List<ManualVendorSpendThreshold> items) {
        List<ManualVendorSpendThresholdView> views = new ArrayList<>();
        for (ManualVendorSpendThreshold item : items) {
            views.add(toManualVendorSpendThresholdView(item));
        }
        return views;
    }

    public static double sumManualVendorSpendThresholdView(ManualVendorSpendThresholdView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedValueDate + parsedMinimum;
    }
}
