package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledNavQuotaViews {
    private ScheduledNavQuotaViews() {}

    public static ScheduledNavQuotaView toScheduledNavQuotaView(ScheduledNavQuota item) {
        return new ScheduledNavQuotaView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getCountry(),
                item.getInvoiceRef(),
                item.getNotes(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledNavQuotaView> toScheduledNavQuotaViews(List<ScheduledNavQuota> items) {
        List<ScheduledNavQuotaView> views = new ArrayList<>();
        for (ScheduledNavQuota item : items) {
            views.add(toScheduledNavQuotaView(item));
        }
        return views;
    }

    public static double sumScheduledNavQuotaView(ScheduledNavQuotaView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return (double) parsedAttempts + parsedAmount + (double) parsedWindowDays;
    }
}
