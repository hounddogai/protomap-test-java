package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackVendorSpendSegmentViews {
    private FallbackVendorSpendSegmentViews() {}

    public static FallbackVendorSpendSegmentView toFallbackVendorSpendSegmentView(FallbackVendorSpendSegment item) {
        return new FallbackVendorSpendSegmentView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getCountry(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackVendorSpendSegmentView> toFallbackVendorSpendSegmentViews(List<FallbackVendorSpendSegment> items) {
        List<FallbackVendorSpendSegmentView> views = new ArrayList<>();
        for (FallbackVendorSpendSegment item : items) {
            views.add(toFallbackVendorSpendSegmentView(item));
        }
        return views;
    }

    public static double sumFallbackVendorSpendSegmentView(FallbackVendorSpendSegmentView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedExposure + parsedFxRate;
    }
}
