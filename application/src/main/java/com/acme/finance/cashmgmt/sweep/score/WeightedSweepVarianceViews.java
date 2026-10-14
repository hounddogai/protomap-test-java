package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedSweepVarianceViews {
    private WeightedSweepVarianceViews() {}

    public static WeightedSweepVarianceView toWeightedSweepVarianceView(WeightedSweepVariance item) {
        return new WeightedSweepVarianceView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCounterparty(),
                item.getCategory(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedSweepVarianceView> toWeightedSweepVarianceViews(List<WeightedSweepVariance> items) {
        List<WeightedSweepVarianceView> views = new ArrayList<>();
        for (WeightedSweepVariance item : items) {
            views.add(toWeightedSweepVarianceView(item));
        }
        return views;
    }

    public static double sumWeightedSweepVarianceView(WeightedSweepVarianceView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedBookingDate + parsedCost + parsedRate;
    }
}
