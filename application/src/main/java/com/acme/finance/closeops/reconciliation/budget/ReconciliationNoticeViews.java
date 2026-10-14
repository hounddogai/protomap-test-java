package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationNoticeViews {
    private ReconciliationNoticeViews() {}

    public static ReconciliationNoticeView toReconciliationNoticeView(ReconciliationNotice item) {
        return new ReconciliationNoticeView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getExpiresAt()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationNoticeView> toReconciliationNoticeViews(List<ReconciliationNotice> items) {
        List<ReconciliationNoticeView> views = new ArrayList<>();
        for (ReconciliationNotice item : items) {
            views.add(toReconciliationNoticeView(item));
        }
        return views;
    }

    public static double sumReconciliationNoticeView(ReconciliationNoticeView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return (double) parsedDurationMinutes + parsedFxRate + parsedThreshold;
    }
}
