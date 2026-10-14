package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedLeaseRuleViews {
    private WeightedLeaseRuleViews() {}

    public static WeightedLeaseRuleView toWeightedLeaseRuleView(WeightedLeaseRule item) {
        return new WeightedLeaseRuleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getGlAccount(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getLocale(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedLeaseRuleView> toWeightedLeaseRuleViews(List<WeightedLeaseRule> items) {
        List<WeightedLeaseRuleView> views = new ArrayList<>();
        for (WeightedLeaseRule item : items) {
            views.add(toWeightedLeaseRuleView(item));
        }
        return views;
    }

    public static double sumWeightedLeaseRuleView(WeightedLeaseRuleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedTaxRate + (double) parsedGraceDays + parsedMargin;
    }
}
