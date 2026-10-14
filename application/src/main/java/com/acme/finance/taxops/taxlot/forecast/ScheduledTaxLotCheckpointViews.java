package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxLotCheckpointViews {
    private ScheduledTaxLotCheckpointViews() {}

    public static ScheduledTaxLotCheckpointView toScheduledTaxLotCheckpointView(ScheduledTaxLotCheckpoint item) {
        return new ScheduledTaxLotCheckpointView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getExternalRef(), 120),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getContactEmail(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTaxLotCheckpointView> toScheduledTaxLotCheckpointViews(List<ScheduledTaxLotCheckpoint> items) {
        List<ScheduledTaxLotCheckpointView> views = new ArrayList<>();
        for (ScheduledTaxLotCheckpoint item : items) {
            views.add(toScheduledTaxLotCheckpointView(item));
        }
        return views;
    }

    public static double sumScheduledTaxLotCheckpointView(ScheduledTaxLotCheckpointView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
