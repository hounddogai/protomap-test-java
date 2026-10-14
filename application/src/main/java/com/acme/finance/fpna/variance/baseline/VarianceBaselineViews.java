package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceBaselineViews {
    private VarianceBaselineViews() {}

    public static VarianceBaselineView toVarianceBaselineView(VarianceBaseline item) {
        return new VarianceBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceBaselineView> toVarianceBaselineViews(List<VarianceBaseline> items) {
        List<VarianceBaselineView> views = new ArrayList<>();
        for (VarianceBaseline item : items) {
            views.add(toVarianceBaselineView(item));
        }
        return views;
    }

    public static double sumVarianceBaselineView(VarianceBaselineView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedRatio + parsedExposure + (double) parsedValueDate;
    }
}
