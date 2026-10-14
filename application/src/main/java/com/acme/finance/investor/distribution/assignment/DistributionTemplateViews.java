package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionTemplateViews {
    private DistributionTemplateViews() {}

    public static DistributionTemplateView toDistributionTemplateView(DistributionTemplate item) {
        return new DistributionTemplateView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.isPinned()),
                item.getSummary(),
                item.getCategory(),
                item.getOwnerId(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionTemplateView> toDistributionTemplateViews(List<DistributionTemplate> items) {
        List<DistributionTemplateView> views = new ArrayList<>();
        for (DistributionTemplate item : items) {
            views.add(toDistributionTemplateView(item));
        }
        return views;
    }

    public static double sumDistributionTemplateView(DistributionTemplateView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedDiscount + (double) parsedGraceDays + parsedCost;
    }
}
