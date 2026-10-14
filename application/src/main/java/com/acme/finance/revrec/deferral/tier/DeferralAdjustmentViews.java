package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralAdjustmentViews {
    private DeferralAdjustmentViews() {}

    public static DeferralAdjustmentView toDeferralAdjustmentView(DeferralAdjustment item) {
        return new DeferralAdjustmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralAdjustmentView> toDeferralAdjustmentViews(List<DeferralAdjustment> items) {
        List<DeferralAdjustmentView> views = new ArrayList<>();
        for (DeferralAdjustment item : items) {
            views.add(toDeferralAdjustmentView(item));
        }
        return views;
    }

    public static double sumDeferralAdjustmentView(DeferralAdjustmentView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedBatchSize + parsedCost + parsedInterestRate;
    }
}
