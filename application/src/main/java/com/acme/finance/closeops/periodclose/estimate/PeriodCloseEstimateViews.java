package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseEstimateViews {
    private PeriodCloseEstimateViews() {}

    public static PeriodCloseEstimateView toPeriodCloseEstimateView(PeriodCloseEstimate item) {
        return new PeriodCloseEstimateView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getOwnerId(), 120),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getLedgerCode(), 80),
                item.getContactEmail(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseEstimateView> toPeriodCloseEstimateViews(List<PeriodCloseEstimate> items) {
        List<PeriodCloseEstimateView> views = new ArrayList<>();
        for (PeriodCloseEstimate item : items) {
            views.add(toPeriodCloseEstimateView(item));
        }
        return views;
    }

    public static double sumPeriodCloseEstimateView(PeriodCloseEstimateView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return parsedDiscount + (double) parsedWindowDays + (double) parsedDurationMinutes;
    }
}
