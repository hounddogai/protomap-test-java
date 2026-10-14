package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualSnapshotViews {
    private AccrualSnapshotViews() {}

    public static AccrualSnapshotView toAccrualSnapshotView(AccrualSnapshot item) {
        return new AccrualSnapshotView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getUpdatedAt()),
                item.getPhone(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualSnapshotView> toAccrualSnapshotViews(List<AccrualSnapshot> items) {
        List<AccrualSnapshotView> views = new ArrayList<>();
        for (AccrualSnapshot item : items) {
            views.add(toAccrualSnapshotView(item));
        }
        return views;
    }

    public static double sumAccrualSnapshotView(AccrualSnapshotView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedTaxRate + (double) parsedSequence + parsedFloorValue;
    }
}
