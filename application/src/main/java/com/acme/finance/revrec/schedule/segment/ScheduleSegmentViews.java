package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleSegmentViews {
    private ScheduleSegmentViews() {}

    public static ScheduleSegmentView toScheduleSegmentView(ScheduleSegment item) {
        return new ScheduleSegmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getUpdatedAt()),
                item.getLedgerCode(),
                Text.truncate(item.getPhone(), 40),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleSegmentView> toScheduleSegmentViews(List<ScheduleSegment> items) {
        List<ScheduleSegmentView> views = new ArrayList<>();
        for (ScheduleSegment item : items) {
            views.add(toScheduleSegmentView(item));
        }
        return views;
    }

    public static double sumScheduleSegmentView(ScheduleSegmentView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedMinimum + (double) parsedUpdatedAt + (double) parsedCapacity;
    }
}
