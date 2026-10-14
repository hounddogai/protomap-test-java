package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryVendorSpendSlotViews {
    private PrimaryVendorSpendSlotViews() {}

    public static PrimaryVendorSpendSlotView toPrimaryVendorSpendSlotView(PrimaryVendorSpendSlot item) {
        return new PrimaryVendorSpendSlotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryVendorSpendSlotView> toPrimaryVendorSpendSlotViews(List<PrimaryVendorSpendSlot> items) {
        List<PrimaryVendorSpendSlotView> views = new ArrayList<>();
        for (PrimaryVendorSpendSlot item : items) {
            views.add(toPrimaryVendorSpendSlotView(item));
        }
        return views;
    }

    public static double sumPrimaryVendorSpendSlotView(PrimaryVendorSpendSlotView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedFloorValue + parsedMaximum + (double) parsedAttempts;
    }
}
