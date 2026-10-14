package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualAuditViews {
    private AccrualAuditViews() {}

    public static AccrualAuditView toAccrualAuditView(AccrualAudit item) {
        return new AccrualAuditView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getContactEmail(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getGraceDays()),
                item.getSummary(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getSource(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualAuditView> toAccrualAuditViews(List<AccrualAudit> items) {
        List<AccrualAuditView> views = new ArrayList<>();
        for (AccrualAudit item : items) {
            views.add(toAccrualAuditView(item));
        }
        return views;
    }

    public static double sumAccrualAuditView(AccrualAuditView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFxRate + (double) parsedGraceDays + (double) parsedCapacity;
    }
}
