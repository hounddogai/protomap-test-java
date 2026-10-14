package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCapitalCallVarianceViews {
    private AdaptiveCapitalCallVarianceViews() {}

    public static AdaptiveCapitalCallVarianceView toAdaptiveCapitalCallVarianceView(AdaptiveCapitalCallVariance item) {
        return new AdaptiveCapitalCallVarianceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getCurrency(), 64),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getQuantity()),
                item.getExternalRef(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCapitalCallVarianceView> toAdaptiveCapitalCallVarianceViews(List<AdaptiveCapitalCallVariance> items) {
        List<AdaptiveCapitalCallVarianceView> views = new ArrayList<>();
        for (AdaptiveCapitalCallVariance item : items) {
            views.add(toAdaptiveCapitalCallVarianceView(item));
        }
        return views;
    }

    public static double sumAdaptiveCapitalCallVarianceView(AdaptiveCapitalCallVarianceView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedRetries + parsedTaxRate + parsedPrincipal;
    }
}
