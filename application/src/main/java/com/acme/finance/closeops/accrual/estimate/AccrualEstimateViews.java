package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualEstimateViews {
    private AccrualEstimateViews() {}

    public static AccrualEstimateView toAccrualEstimateView(AccrualEstimate item) {
        return new AccrualEstimateView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Text.truncate(item.getTimezone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getUnit(),
                Text.truncate(item.getReviewer(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCountry(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualEstimateView> toAccrualEstimateViews(List<AccrualEstimate> items) {
        List<AccrualEstimateView> views = new ArrayList<>();
        for (AccrualEstimate item : items) {
            views.add(toAccrualEstimateView(item));
        }
        return views;
    }

    public static double sumAccrualEstimateView(AccrualEstimateView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedDiscount + parsedCost;
    }
}
