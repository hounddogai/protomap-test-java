package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxLotAuditViews {
    private ScheduledTaxLotAuditViews() {}

    public static ScheduledTaxLotAuditView toScheduledTaxLotAuditView(ScheduledTaxLotAudit item) {
        return new ScheduledTaxLotAuditView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isVisible()),
                item.getTimezone(),
                item.getDescription(),
                item.getCostCenter(),
                Text.truncate(item.getSummary(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTaxLotAuditView> toScheduledTaxLotAuditViews(List<ScheduledTaxLotAudit> items) {
        List<ScheduledTaxLotAuditView> views = new ArrayList<>();
        for (ScheduledTaxLotAudit item : items) {
            views.add(toScheduledTaxLotAuditView(item));
        }
        return views;
    }

    public static double sumScheduledTaxLotAuditView(ScheduledTaxLotAuditView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedRatio + parsedThreshold + (double) parsedBookingDate;
    }
}
