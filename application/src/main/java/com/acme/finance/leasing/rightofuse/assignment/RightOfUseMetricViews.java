package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseMetricViews {
    private RightOfUseMetricViews() {}

    public static RightOfUseMetricView toRightOfUseMetricView(RightOfUseMetric item) {
        return new RightOfUseMetricView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseMetricView> toRightOfUseMetricViews(List<RightOfUseMetric> items) {
        List<RightOfUseMetricView> views = new ArrayList<>();
        for (RightOfUseMetric item : items) {
            views.add(toRightOfUseMetricView(item));
        }
        return views;
    }

    public static double sumRightOfUseMetricView(RightOfUseMetricView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedPrincipal + parsedMinimum;
    }
}
