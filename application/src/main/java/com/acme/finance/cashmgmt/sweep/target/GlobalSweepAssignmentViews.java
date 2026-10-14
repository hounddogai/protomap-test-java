package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSweepAssignmentViews {
    private GlobalSweepAssignmentViews() {}

    public static GlobalSweepAssignmentView toGlobalSweepAssignmentView(GlobalSweepAssignment item) {
        return new GlobalSweepAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getNotes(),
                Integer.toString(item.getBatchSize()),
                item.getLocale(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSweepAssignmentView> toGlobalSweepAssignmentViews(List<GlobalSweepAssignment> items) {
        List<GlobalSweepAssignmentView> views = new ArrayList<>();
        for (GlobalSweepAssignment item : items) {
            views.add(toGlobalSweepAssignmentView(item));
        }
        return views;
    }

    public static double sumGlobalSweepAssignmentView(GlobalSweepAssignmentView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedBatchSize + parsedRate + (double) parsedDurationMinutes;
    }
}
