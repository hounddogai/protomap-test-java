package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementPlanViews {
    private RemeasurementPlanViews() {}

    public static RemeasurementPlanView toRemeasurementPlanView(RemeasurementPlan item) {
        return new RemeasurementPlanView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getEntityCode(),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementPlanView> toRemeasurementPlanViews(List<RemeasurementPlan> items) {
        List<RemeasurementPlanView> views = new ArrayList<>();
        for (RemeasurementPlan item : items) {
            views.add(toRemeasurementPlanView(item));
        }
        return views;
    }

    public static double sumRemeasurementPlanView(RemeasurementPlanView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedMargin + parsedPrincipal;
    }
}
