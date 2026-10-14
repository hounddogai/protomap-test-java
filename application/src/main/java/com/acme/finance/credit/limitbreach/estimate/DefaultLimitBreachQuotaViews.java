package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultLimitBreachQuotaViews {
    private DefaultLimitBreachQuotaViews() {}

    public static DefaultLimitBreachQuotaView toDefaultLimitBreachQuotaView(DefaultLimitBreachQuota item) {
        return new DefaultLimitBreachQuotaView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getStartsAt()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultLimitBreachQuotaView> toDefaultLimitBreachQuotaViews(List<DefaultLimitBreachQuota> items) {
        List<DefaultLimitBreachQuotaView> views = new ArrayList<>();
        for (DefaultLimitBreachQuota item : items) {
            views.add(toDefaultLimitBreachQuotaView(item));
        }
        return views;
    }

    public static double sumDefaultLimitBreachQuotaView(DefaultLimitBreachQuotaView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedScore + parsedInterestRate + (double) parsedQuantity;
    }
}
