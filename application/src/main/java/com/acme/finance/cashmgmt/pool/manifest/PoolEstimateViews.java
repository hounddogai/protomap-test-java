package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolEstimateViews {
    private PoolEstimateViews() {}

    public static PoolEstimateView toPoolEstimateView(PoolEstimate item) {
        return new PoolEstimateView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Text.truncate(item.getNotes(), 64),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getTenorDays()),
                item.getCounterparty(),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolEstimateView> toPoolEstimateViews(List<PoolEstimate> items) {
        List<PoolEstimateView> views = new ArrayList<>();
        for (PoolEstimate item : items) {
            views.add(toPoolEstimateView(item));
        }
        return views;
    }

    public static double sumPoolEstimateView(PoolEstimateView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedDurationMinutes + parsedAmount + parsedMargin;
    }
}
