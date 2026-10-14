package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleSlotViews {
    private ScheduleSlotViews() {}

    public static ScheduleSlotView toScheduleSlotView(ScheduleSlot item) {
        return new ScheduleSlotView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getSource(), 80),
                Integer.toString(item.getUpdatedAt()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleSlotView> toScheduleSlotViews(List<ScheduleSlot> items) {
        List<ScheduleSlotView> views = new ArrayList<>();
        for (ScheduleSlot item : items) {
            views.add(toScheduleSlotView(item));
        }
        return views;
    }

    public static double sumScheduleSlotView(ScheduleSlotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedValueDate + (double) parsedUpdatedAt + parsedExposure;
    }
}
