package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalStatutoryReturnMetricViews {
    private GlobalStatutoryReturnMetricViews() {}

    public static GlobalStatutoryReturnMetricView toGlobalStatutoryReturnMetricView(GlobalStatutoryReturnMetric item) {
        return new GlobalStatutoryReturnMetricView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Text.truncate(item.getSegment(), 80),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRetries()),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getRevision()),
                item.getDescription(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalStatutoryReturnMetricView> toGlobalStatutoryReturnMetricViews(List<GlobalStatutoryReturnMetric> items) {
        List<GlobalStatutoryReturnMetricView> views = new ArrayList<>();
        for (GlobalStatutoryReturnMetric item : items) {
            views.add(toGlobalStatutoryReturnMetricView(item));
        }
        return views;
    }

    public static double sumGlobalStatutoryReturnMetricView(GlobalStatutoryReturnMetricView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRetries + (double) parsedExpiresAt + (double) parsedRevision;
    }
}
