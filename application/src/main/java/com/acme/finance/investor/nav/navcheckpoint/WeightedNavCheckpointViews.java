package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedNavCheckpointViews {
    private WeightedNavCheckpointViews() {}

    public static WeightedNavCheckpointView toWeightedNavCheckpointView(WeightedNavCheckpoint item) {
        return new WeightedNavCheckpointView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getTimezone(),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.isPinned()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedNavCheckpointView> toWeightedNavCheckpointViews(List<WeightedNavCheckpoint> items) {
        List<WeightedNavCheckpointView> views = new ArrayList<>();
        for (WeightedNavCheckpoint item : items) {
            views.add(toWeightedNavCheckpointView(item));
        }
        return views;
    }

    public static double sumWeightedNavCheckpointView(WeightedNavCheckpointView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedMaximum + parsedInterestRate;
    }
}
