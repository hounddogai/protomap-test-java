package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationAuditViews {
    private PerformanceObligationAuditViews() {}

    public static PerformanceObligationAuditView toPerformanceObligationAuditView(PerformanceObligationAudit item) {
        return new PerformanceObligationAuditView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                item.getTitle(),
                Text.truncate(item.getReviewer(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getSegment(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationAuditView> toPerformanceObligationAuditViews(List<PerformanceObligationAudit> items) {
        List<PerformanceObligationAuditView> views = new ArrayList<>();
        for (PerformanceObligationAudit item : items) {
            views.add(toPerformanceObligationAuditView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationAuditView(PerformanceObligationAuditView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBatchSize + parsedRatio + (double) parsedExpiresAt;
    }
}
