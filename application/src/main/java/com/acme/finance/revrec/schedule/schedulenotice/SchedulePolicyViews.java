package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SchedulePolicyViews {
    private SchedulePolicyViews() {}

    public static SchedulePolicyView toSchedulePolicyView(SchedulePolicy item) {
        return new SchedulePolicyView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getPhone(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SchedulePolicyView> toSchedulePolicyViews(List<SchedulePolicy> items) {
        List<SchedulePolicyView> views = new ArrayList<>();
        for (SchedulePolicy item : items) {
            views.add(toSchedulePolicyView(item));
        }
        return views;
    }

    public static double sumSchedulePolicyView(SchedulePolicyView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedStartsAt;
    }
}
