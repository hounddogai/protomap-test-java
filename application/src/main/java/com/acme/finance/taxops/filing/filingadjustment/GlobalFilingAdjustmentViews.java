package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalFilingAdjustmentViews {
    private GlobalFilingAdjustmentViews() {}

    public static GlobalFilingAdjustmentView toGlobalFilingAdjustmentView(GlobalFilingAdjustment item) {
        return new GlobalFilingAdjustmentView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalFilingAdjustmentView> toGlobalFilingAdjustmentViews(List<GlobalFilingAdjustment> items) {
        List<GlobalFilingAdjustmentView> views = new ArrayList<>();
        for (GlobalFilingAdjustment item : items) {
            views.add(toGlobalFilingAdjustmentView(item));
        }
        return views;
    }

    public static double sumGlobalFilingAdjustmentView(GlobalFilingAdjustmentView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedCost + (double) parsedVersion + parsedExposure;
    }
}
