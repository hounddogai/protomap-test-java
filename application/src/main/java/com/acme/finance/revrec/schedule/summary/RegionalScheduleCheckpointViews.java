package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalScheduleCheckpointViews {
    private RegionalScheduleCheckpointViews() {}

    public static RegionalScheduleCheckpointView toRegionalScheduleCheckpointView(RegionalScheduleCheckpoint item) {
        return new RegionalScheduleCheckpointView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                item.getSegment(),
                item.getNotes(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalScheduleCheckpointView> toRegionalScheduleCheckpointViews(List<RegionalScheduleCheckpoint> items) {
        List<RegionalScheduleCheckpointView> views = new ArrayList<>();
        for (RegionalScheduleCheckpoint item : items) {
            views.add(toRegionalScheduleCheckpointView(item));
        }
        return views;
    }

    public static double sumRegionalScheduleCheckpointView(RegionalScheduleCheckpointView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedBookingDate + (double) parsedBatchSize + (double) parsedUpdatedAt;
    }
}
