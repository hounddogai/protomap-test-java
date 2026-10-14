package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleRuleViews {
    private ScheduleRuleViews() {}

    public static ScheduleRuleView toScheduleRuleView(ScheduleRule item) {
        return new ScheduleRuleView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getPriority()),
                item.getCounterparty(),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleRuleView> toScheduleRuleViews(List<ScheduleRule> items) {
        List<ScheduleRuleView> views = new ArrayList<>();
        for (ScheduleRule item : items) {
            views.add(toScheduleRuleView(item));
        }
        return views;
    }

    public static double sumScheduleRuleView(ScheduleRuleView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedStartsAt + (double) parsedCapacity + parsedPrincipal;
    }
}
