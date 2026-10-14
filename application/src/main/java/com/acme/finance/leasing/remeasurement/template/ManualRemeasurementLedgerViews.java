package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRemeasurementLedgerViews {
    private ManualRemeasurementLedgerViews() {}

    public static ManualRemeasurementLedgerView toManualRemeasurementLedgerView(ManualRemeasurementLedger item) {
        return new ManualRemeasurementLedgerView(
                item.getCode(),
                item.getLabel(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getUpdatedAt()),
                item.getCurrency(),
                item.getDescription(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualRemeasurementLedgerView> toManualRemeasurementLedgerViews(List<ManualRemeasurementLedger> items) {
        List<ManualRemeasurementLedgerView> views = new ArrayList<>();
        for (ManualRemeasurementLedger item : items) {
            views.add(toManualRemeasurementLedgerView(item));
        }
        return views;
    }

    public static double sumManualRemeasurementLedgerView(ManualRemeasurementLedgerView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedFloorValue + (double) parsedUpdatedAt + parsedRate;
    }
}
