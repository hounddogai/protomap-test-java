package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementRuleViews {
    private RemeasurementRuleViews() {}

    public static RemeasurementRuleView toRemeasurementRuleView(RemeasurementRule item) {
        return new RemeasurementRuleView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getCountry(), 80),
                Integer.toString(item.getValueDate()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementRuleView> toRemeasurementRuleViews(List<RemeasurementRule> items) {
        List<RemeasurementRuleView> views = new ArrayList<>();
        for (RemeasurementRule item : items) {
            views.add(toRemeasurementRuleView(item));
        }
        return views;
    }

    public static double sumRemeasurementRuleView(RemeasurementRuleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedFloorValue + (double) parsedAttempts + (double) parsedValueDate;
    }
}
