package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalTaxReturnAdjustmentViews {
    private RegionalTaxReturnAdjustmentViews() {}

    public static RegionalTaxReturnAdjustmentView toRegionalTaxReturnAdjustmentView(RegionalTaxReturnAdjustment item) {
        return new RegionalTaxReturnAdjustmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getGlAccount(),
                item.getEntityCode(),
                item.getInvoiceRef(),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalTaxReturnAdjustmentView> toRegionalTaxReturnAdjustmentViews(List<RegionalTaxReturnAdjustment> items) {
        List<RegionalTaxReturnAdjustmentView> views = new ArrayList<>();
        for (RegionalTaxReturnAdjustment item : items) {
            views.add(toRegionalTaxReturnAdjustmentView(item));
        }
        return views;
    }

    public static double sumRegionalTaxReturnAdjustmentView(RegionalTaxReturnAdjustmentView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedMinimum + parsedExposure + parsedThreshold;
    }
}
