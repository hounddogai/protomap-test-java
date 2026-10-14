package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementMappingViews {
    private RemeasurementMappingViews() {}

    public static RemeasurementMappingView toRemeasurementMappingView(RemeasurementMapping item) {
        return new RemeasurementMappingView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getCounterparty(), 80),
                Integer.toString(item.getValueDate()),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementMappingView> toRemeasurementMappingViews(List<RemeasurementMapping> items) {
        List<RemeasurementMappingView> views = new ArrayList<>();
        for (RemeasurementMapping item : items) {
            views.add(toRemeasurementMappingView(item));
        }
        return views;
    }

    public static double sumRemeasurementMappingView(RemeasurementMappingView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedLimit + (double) parsedValueDate + (double) parsedVersion;
    }
}
