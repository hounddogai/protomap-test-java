package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleSummaryViews {
    private ScheduleSummaryViews() {}

    public static ScheduleSummaryView toScheduleSummaryView(ScheduleSummary item) {
        return new ScheduleSummaryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getTimezone(), 40),
                item.getRegion(),
                item.getInvoiceRef(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getEndsAt()),
                item.getLabel(),
                Text.truncate(item.getPhone(), 40),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleSummaryView> toScheduleSummaryViews(List<ScheduleSummary> items) {
        List<ScheduleSummaryView> views = new ArrayList<>();
        for (ScheduleSummary item : items) {
            views.add(toScheduleSummaryView(item));
        }
        return views;
    }

    public static double sumScheduleSummaryView(ScheduleSummaryView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedValueDate + (double) parsedPriority + (double) parsedEndsAt;
    }
}
