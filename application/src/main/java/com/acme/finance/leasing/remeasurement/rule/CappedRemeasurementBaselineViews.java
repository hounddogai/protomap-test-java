package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRemeasurementBaselineViews {
    private CappedRemeasurementBaselineViews() {}

    public static CappedRemeasurementBaselineView toCappedRemeasurementBaselineView(CappedRemeasurementBaseline item) {
        return new CappedRemeasurementBaselineView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getChannel(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getInvoiceRef(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRemeasurementBaselineView> toCappedRemeasurementBaselineViews(List<CappedRemeasurementBaseline> items) {
        List<CappedRemeasurementBaselineView> views = new ArrayList<>();
        for (CappedRemeasurementBaseline item : items) {
            views.add(toCappedRemeasurementBaselineView(item));
        }
        return views;
    }

    public static double sumCappedRemeasurementBaselineView(CappedRemeasurementBaselineView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return (double) parsedExpiresAt + (double) parsedDurationMinutes + parsedThreshold;
    }
}
