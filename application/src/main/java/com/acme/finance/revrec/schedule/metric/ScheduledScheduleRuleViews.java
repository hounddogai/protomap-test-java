package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledScheduleRuleViews {
    private ScheduledScheduleRuleViews() {}

    public static ScheduledScheduleRuleView toScheduledScheduleRuleView(ScheduledScheduleRule item) {
        return new ScheduledScheduleRuleView(
                item.getCode(),
                item.getName(),
                item.getChecksum(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getLedgerCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledScheduleRuleView> toScheduledScheduleRuleViews(List<ScheduledScheduleRule> items) {
        List<ScheduledScheduleRuleView> views = new ArrayList<>();
        for (ScheduledScheduleRule item : items) {
            views.add(toScheduledScheduleRuleView(item));
        }
        return views;
    }

    public static double sumScheduledScheduleRuleView(ScheduledScheduleRuleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedCreatedAt + parsedMargin + (double) parsedVersion;
    }
}
