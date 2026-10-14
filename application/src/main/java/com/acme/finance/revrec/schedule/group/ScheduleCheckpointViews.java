package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleCheckpointViews {
    private ScheduleCheckpointViews() {}

    public static ScheduleCheckpointView toScheduleCheckpointView(ScheduleCheckpoint item) {
        return new ScheduleCheckpointView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleCheckpointView> toScheduleCheckpointViews(List<ScheduleCheckpoint> items) {
        List<ScheduleCheckpointView> views = new ArrayList<>();
        for (ScheduleCheckpoint item : items) {
            views.add(toScheduleCheckpointView(item));
        }
        return views;
    }

    public static double sumScheduleCheckpointView(ScheduleCheckpointView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedGraceDays + parsedTaxRate + (double) parsedBatchSize;
    }
}
