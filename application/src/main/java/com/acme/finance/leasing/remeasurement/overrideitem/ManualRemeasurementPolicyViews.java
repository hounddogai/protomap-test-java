package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRemeasurementPolicyViews {
    private ManualRemeasurementPolicyViews() {}

    public static ManualRemeasurementPolicyView toManualRemeasurementPolicyView(ManualRemeasurementPolicy item) {
        return new ManualRemeasurementPolicyView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getSequence()),
                item.getLocale(),
                item.getLedgerCode(),
                item.getDescription(),
                String.valueOf(item.isPinned()),
                item.getTimezone(),
                Text.truncate(item.getChecksum(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualRemeasurementPolicyView> toManualRemeasurementPolicyViews(List<ManualRemeasurementPolicy> items) {
        List<ManualRemeasurementPolicyView> views = new ArrayList<>();
        for (ManualRemeasurementPolicy item : items) {
            views.add(toManualRemeasurementPolicyView(item));
        }
        return views;
    }

    public static double sumManualRemeasurementPolicyView(ManualRemeasurementPolicyView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedSequence + parsedCost;
    }
}
