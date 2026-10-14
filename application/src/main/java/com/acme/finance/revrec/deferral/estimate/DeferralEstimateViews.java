package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralEstimateViews {
    private DeferralEstimateViews() {}

    public static DeferralEstimateView toDeferralEstimateView(DeferralEstimate item) {
        return new DeferralEstimateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getCostCenter(), 40),
                Integer.toString(item.getRetries()),
                item.getFiscalPeriod(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralEstimateView> toDeferralEstimateViews(List<DeferralEstimate> items) {
        List<DeferralEstimateView> views = new ArrayList<>();
        for (DeferralEstimate item : items) {
            views.add(toDeferralEstimateView(item));
        }
        return views;
    }

    public static double sumDeferralEstimateView(DeferralEstimateView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedCreatedAt + parsedBudget + (double) parsedRetries;
    }
}
