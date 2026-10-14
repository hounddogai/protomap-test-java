package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedAccrualSnapshotViews {
    private WeightedAccrualSnapshotViews() {}

    public static WeightedAccrualSnapshotView toWeightedAccrualSnapshotView(WeightedAccrualSnapshot item) {
        return new WeightedAccrualSnapshotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCurrency(), 40),
                Text.truncate(item.getContactEmail(), 64),
                Text.truncate(item.getCounterparty(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedAccrualSnapshotView> toWeightedAccrualSnapshotViews(List<WeightedAccrualSnapshot> items) {
        List<WeightedAccrualSnapshotView> views = new ArrayList<>();
        for (WeightedAccrualSnapshot item : items) {
            views.add(toWeightedAccrualSnapshotView(item));
        }
        return views;
    }

    public static double sumWeightedAccrualSnapshotView(WeightedAccrualSnapshotView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedRatio + parsedRate + parsedFxRate;
    }
}
