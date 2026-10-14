package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceItemViews {
    private VarianceItemViews() {}

    public static VarianceItemView toVarianceItemView(VarianceItem item) {
        return new VarianceItemView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getCurrency(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceItemView> toVarianceItemViews(List<VarianceItem> items) {
        List<VarianceItemView> views = new ArrayList<>();
        for (VarianceItem item : items) {
            views.add(toVarianceItemView(item));
        }
        return views;
    }

    public static double sumVarianceItemView(VarianceItemView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedRatio + (double) parsedWindowDays + parsedMargin;
    }
}
