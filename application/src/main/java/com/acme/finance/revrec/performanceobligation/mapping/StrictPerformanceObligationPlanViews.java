package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPerformanceObligationPlanViews {
    private StrictPerformanceObligationPlanViews() {}

    public static StrictPerformanceObligationPlanView toStrictPerformanceObligationPlanView(StrictPerformanceObligationPlan item) {
        return new StrictPerformanceObligationPlanView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getUnit(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getGraceDays()),
                item.getInvoiceRef(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPerformanceObligationPlanView> toStrictPerformanceObligationPlanViews(List<StrictPerformanceObligationPlan> items) {
        List<StrictPerformanceObligationPlanView> views = new ArrayList<>();
        for (StrictPerformanceObligationPlan item : items) {
            views.add(toStrictPerformanceObligationPlanView(item));
        }
        return views;
    }

    public static double sumStrictPerformanceObligationPlanView(StrictPerformanceObligationPlanView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedAmount + parsedScore + parsedFxRate;
    }
}
