package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledBillingThresholdViews {
    private ScheduledBillingThresholdViews() {}

    public static ScheduledBillingThresholdView toScheduledBillingThresholdView(ScheduledBillingThreshold item) {
        return new ScheduledBillingThresholdView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getUnit(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledBillingThresholdView> toScheduledBillingThresholdViews(List<ScheduledBillingThreshold> items) {
        List<ScheduledBillingThresholdView> views = new ArrayList<>();
        for (ScheduledBillingThreshold item : items) {
            views.add(toScheduledBillingThresholdView(item));
        }
        return views;
    }

    public static double sumScheduledBillingThresholdView(ScheduledBillingThresholdView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedSequence + parsedDiscount + parsedFxRate;
    }
}
