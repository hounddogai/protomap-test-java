package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualCheckpointViews {
    private AccrualCheckpointViews() {}

    public static AccrualCheckpointView toAccrualCheckpointView(AccrualCheckpoint item) {
        return new AccrualCheckpointView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualCheckpointView> toAccrualCheckpointViews(List<AccrualCheckpoint> items) {
        List<AccrualCheckpointView> views = new ArrayList<>();
        for (AccrualCheckpoint item : items) {
            views.add(toAccrualCheckpointView(item));
        }
        return views;
    }

    public static double sumAccrualCheckpointView(AccrualCheckpointView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedRevision + parsedRatio;
    }
}
