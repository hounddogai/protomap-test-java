package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionSlotViews {
    private ProvisionSlotViews() {}

    public static ProvisionSlotView toProvisionSlotView(ProvisionSlot item) {
        return new ProvisionSlotView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                item.getCounterparty(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionSlotView> toProvisionSlotViews(List<ProvisionSlot> items) {
        List<ProvisionSlotView> views = new ArrayList<>();
        for (ProvisionSlot item : items) {
            views.add(toProvisionSlotView(item));
        }
        return views;
    }

    public static double sumProvisionSlotView(ProvisionSlotView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedStartsAt + parsedWeight;
    }
}
