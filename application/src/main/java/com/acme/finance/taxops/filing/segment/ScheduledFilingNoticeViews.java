package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledFilingNoticeViews {
    private ScheduledFilingNoticeViews() {}

    public static ScheduledFilingNoticeView toScheduledFilingNoticeView(ScheduledFilingNotice item) {
        return new ScheduledFilingNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getUnit(), 64),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledFilingNoticeView> toScheduledFilingNoticeViews(List<ScheduledFilingNotice> items) {
        List<ScheduledFilingNoticeView> views = new ArrayList<>();
        for (ScheduledFilingNotice item : items) {
            views.add(toScheduledFilingNoticeView(item));
        }
        return views;
    }

    public static double sumScheduledFilingNoticeView(ScheduledFilingNoticeView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedTenorDays + parsedMaximum + (double) parsedVersion;
    }
}
