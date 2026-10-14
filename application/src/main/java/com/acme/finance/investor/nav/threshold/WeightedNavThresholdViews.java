package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedNavThresholdViews {
    private WeightedNavThresholdViews() {}

    public static WeightedNavThresholdView toWeightedNavThresholdView(WeightedNavThreshold item) {
        return new WeightedNavThresholdView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getLimit()),
                item.getName(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getChannel(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedNavThresholdView> toWeightedNavThresholdViews(List<WeightedNavThreshold> items) {
        List<WeightedNavThresholdView> views = new ArrayList<>();
        for (WeightedNavThreshold item : items) {
            views.add(toWeightedNavThresholdView(item));
        }
        return views;
    }

    public static double sumWeightedNavThresholdView(WeightedNavThresholdView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedLimit + (double) parsedSequence + parsedExposure;
    }
}
