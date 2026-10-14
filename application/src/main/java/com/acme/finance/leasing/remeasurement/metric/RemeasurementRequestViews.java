package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementRequestViews {
    private RemeasurementRequestViews() {}

    public static RemeasurementRequestView toRemeasurementRequestView(RemeasurementRequest item) {
        return new RemeasurementRequestView(
                item.getCode(),
                item.getLabel(),
                item.getEntityCode(),
                Text.truncate(item.getCounterparty(), 80),
                Integer.toString(item.getPriority()),
                item.getName(),
                Text.truncate(item.getGlAccount(), 120),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementRequestView> toRemeasurementRequestViews(List<RemeasurementRequest> items) {
        List<RemeasurementRequestView> views = new ArrayList<>();
        for (RemeasurementRequest item : items) {
            views.add(toRemeasurementRequestView(item));
        }
        return views;
    }

    public static double sumRemeasurementRequestView(RemeasurementRequestView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedPriority + (double) parsedTenorDays + (double) parsedQuantity;
    }
}
