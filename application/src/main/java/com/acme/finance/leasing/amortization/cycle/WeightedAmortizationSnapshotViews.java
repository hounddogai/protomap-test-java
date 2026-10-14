package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedAmortizationSnapshotViews {
    private WeightedAmortizationSnapshotViews() {}

    public static WeightedAmortizationSnapshotView toWeightedAmortizationSnapshotView(WeightedAmortizationSnapshot item) {
        return new WeightedAmortizationSnapshotView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getValueDate()),
                item.getCountry(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedAmortizationSnapshotView> toWeightedAmortizationSnapshotViews(List<WeightedAmortizationSnapshot> items) {
        List<WeightedAmortizationSnapshotView> views = new ArrayList<>();
        for (WeightedAmortizationSnapshot item : items) {
            views.add(toWeightedAmortizationSnapshotView(item));
        }
        return views;
    }

    public static double sumWeightedAmortizationSnapshotView(WeightedAmortizationSnapshotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
