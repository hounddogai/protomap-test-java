package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledDistributionAuditViews {
    private ScheduledDistributionAuditViews() {}

    public static ScheduledDistributionAuditView toScheduledDistributionAuditView(ScheduledDistributionAudit item) {
        return new ScheduledDistributionAuditView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getChecksum(), 40),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getCategory(), 40),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledDistributionAuditView> toScheduledDistributionAuditViews(List<ScheduledDistributionAudit> items) {
        List<ScheduledDistributionAuditView> views = new ArrayList<>();
        for (ScheduledDistributionAudit item : items) {
            views.add(toScheduledDistributionAuditView(item));
        }
        return views;
    }

    public static double sumScheduledDistributionAuditView(ScheduledDistributionAuditView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return parsedScore + (double) parsedVersion + (double) parsedTenorDays;
    }
}
