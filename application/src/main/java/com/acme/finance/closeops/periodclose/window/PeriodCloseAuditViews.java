package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseAuditViews {
    private PeriodCloseAuditViews() {}

    public static PeriodCloseAuditView toPeriodCloseAuditView(PeriodCloseAudit item) {
        return new PeriodCloseAuditView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getExternalRef(), 64),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getGlAccount(), 120),
                item.getDescription(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseAuditView> toPeriodCloseAuditViews(List<PeriodCloseAudit> items) {
        List<PeriodCloseAuditView> views = new ArrayList<>();
        for (PeriodCloseAudit item : items) {
            views.add(toPeriodCloseAuditView(item));
        }
        return views;
    }

    public static double sumPeriodCloseAuditView(PeriodCloseAuditView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedWeight + parsedMinimum + (double) parsedGraceDays;
    }
}
