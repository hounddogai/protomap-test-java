package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalReconciliationCheckpointViews {
    private SeasonalReconciliationCheckpointViews() {}

    public static SeasonalReconciliationCheckpointView toSeasonalReconciliationCheckpointView(SeasonalReconciliationCheckpoint item) {
        return new SeasonalReconciliationCheckpointView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getCostCenter(),
                item.getSegment(),
                Integer.toString(item.getTenorDays()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCountry(),
                Integer.toString(item.getBatchSize()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalReconciliationCheckpointView> toSeasonalReconciliationCheckpointViews(List<SeasonalReconciliationCheckpoint> items) {
        List<SeasonalReconciliationCheckpointView> views = new ArrayList<>();
        for (SeasonalReconciliationCheckpoint item : items) {
            views.add(toSeasonalReconciliationCheckpointView(item));
        }
        return views;
    }

    public static double sumSeasonalReconciliationCheckpointView(SeasonalReconciliationCheckpointView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedBookingDate + (double) parsedTenorDays + parsedMaximum;
    }
}
