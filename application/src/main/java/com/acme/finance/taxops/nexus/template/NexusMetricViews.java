package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusMetricViews {
    private NexusMetricViews() {}

    public static NexusMetricView toNexusMetricView(NexusMetric item) {
        return new NexusMetricView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Text.truncate(item.getGlAccount(), 120),
                item.getDescription(),
                item.getName(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusMetricView> toNexusMetricViews(List<NexusMetric> items) {
        List<NexusMetricView> views = new ArrayList<>();
        for (NexusMetric item : items) {
            views.add(toNexusMetricView(item));
        }
        return views;
    }

    public static double sumNexusMetricView(NexusMetricView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
