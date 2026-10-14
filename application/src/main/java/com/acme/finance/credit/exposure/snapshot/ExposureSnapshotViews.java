package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureSnapshotViews {
    private ExposureSnapshotViews() {}

    public static ExposureSnapshotView toExposureSnapshotView(ExposureSnapshot item) {
        return new ExposureSnapshotView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getLedgerCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureSnapshotView> toExposureSnapshotViews(List<ExposureSnapshot> items) {
        List<ExposureSnapshotView> views = new ArrayList<>();
        for (ExposureSnapshot item : items) {
            views.add(toExposureSnapshotView(item));
        }
        return views;
    }

    public static double sumExposureSnapshotView(ExposureSnapshotView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedFloorValue + parsedBudget + parsedInterestRate;
    }
}
