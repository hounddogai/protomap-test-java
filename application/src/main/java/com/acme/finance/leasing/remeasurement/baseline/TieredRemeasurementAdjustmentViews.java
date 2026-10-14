package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredRemeasurementAdjustmentViews {
    private TieredRemeasurementAdjustmentViews() {}

    public static TieredRemeasurementAdjustmentView toTieredRemeasurementAdjustmentView(TieredRemeasurementAdjustment item) {
        return new TieredRemeasurementAdjustmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBookingDate()),
                item.getSource(),
                Text.truncate(item.getPhone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredRemeasurementAdjustmentView> toTieredRemeasurementAdjustmentViews(List<TieredRemeasurementAdjustment> items) {
        List<TieredRemeasurementAdjustmentView> views = new ArrayList<>();
        for (TieredRemeasurementAdjustment item : items) {
            views.add(toTieredRemeasurementAdjustmentView(item));
        }
        return views;
    }

    public static double sumTieredRemeasurementAdjustmentView(TieredRemeasurementAdjustmentView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedValueDate + (double) parsedBookingDate + parsedApprovalLimit;
    }
}
