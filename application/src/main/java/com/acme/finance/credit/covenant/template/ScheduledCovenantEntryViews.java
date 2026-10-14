package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledCovenantEntryViews {
    private ScheduledCovenantEntryViews() {}

    public static ScheduledCovenantEntryView toScheduledCovenantEntryView(ScheduledCovenantEntry item) {
        return new ScheduledCovenantEntryView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getCountry(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getGlAccount(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledCovenantEntryView> toScheduledCovenantEntryViews(List<ScheduledCovenantEntry> items) {
        List<ScheduledCovenantEntryView> views = new ArrayList<>();
        for (ScheduledCovenantEntry item : items) {
            views.add(toScheduledCovenantEntryView(item));
        }
        return views;
    }

    public static double sumScheduledCovenantEntryView(ScheduledCovenantEntryView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedApprovalLimit + parsedMargin + (double) parsedPriority;
    }
}
