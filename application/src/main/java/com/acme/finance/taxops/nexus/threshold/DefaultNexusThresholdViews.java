package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultNexusThresholdViews {
    private DefaultNexusThresholdViews() {}

    public static DefaultNexusThresholdView toDefaultNexusThresholdView(DefaultNexusThreshold item) {
        return new DefaultNexusThresholdView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getTenorDays()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultNexusThresholdView> toDefaultNexusThresholdViews(List<DefaultNexusThreshold> items) {
        List<DefaultNexusThresholdView> views = new ArrayList<>();
        for (DefaultNexusThreshold item : items) {
            views.add(toDefaultNexusThresholdView(item));
        }
        return views;
    }

    public static double sumDefaultNexusThresholdView(DefaultNexusThresholdView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedAmount + parsedExposure + (double) parsedStartsAt;
    }
}
