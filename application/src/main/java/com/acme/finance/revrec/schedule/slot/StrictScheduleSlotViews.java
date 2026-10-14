package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictScheduleSlotViews {
    private StrictScheduleSlotViews() {}

    public static StrictScheduleSlotView toStrictScheduleSlotView(StrictScheduleSlot item) {
        return new StrictScheduleSlotView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getTimezone(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getChecksum(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictScheduleSlotView> toStrictScheduleSlotViews(List<StrictScheduleSlot> items) {
        List<StrictScheduleSlotView> views = new ArrayList<>();
        for (StrictScheduleSlot item : items) {
            views.add(toStrictScheduleSlotView(item));
        }
        return views;
    }

    public static double sumStrictScheduleSlotView(StrictScheduleSlotView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedDiscount + (double) parsedEndsAt + parsedScore;
    }
}
