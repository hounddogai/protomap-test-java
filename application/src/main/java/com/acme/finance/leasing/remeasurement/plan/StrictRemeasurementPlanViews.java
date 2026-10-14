package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictRemeasurementPlanViews {
    private StrictRemeasurementPlanViews() {}

    public static StrictRemeasurementPlanView toStrictRemeasurementPlanView(StrictRemeasurementPlan item) {
        return new StrictRemeasurementPlanView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getReviewer(), 40),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictRemeasurementPlanView> toStrictRemeasurementPlanViews(List<StrictRemeasurementPlan> items) {
        List<StrictRemeasurementPlanView> views = new ArrayList<>();
        for (StrictRemeasurementPlan item : items) {
            views.add(toStrictRemeasurementPlanView(item));
        }
        return views;
    }

    public static double sumStrictRemeasurementPlanView(StrictRemeasurementPlanView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
