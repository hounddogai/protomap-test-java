package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingForecastTargetViews {
    private RollingForecastTargetViews() {}

    public static RollingForecastTargetView toRollingForecastTargetView(RollingForecastTarget item) {
        return new RollingForecastTargetView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingForecastTargetView> toRollingForecastTargetViews(List<RollingForecastTarget> items) {
        List<RollingForecastTargetView> views = new ArrayList<>();
        for (RollingForecastTarget item : items) {
            views.add(toRollingForecastTargetView(item));
        }
        return views;
    }

    public static double sumRollingForecastTargetView(RollingForecastTargetView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedRevision + parsedInterestRate + parsedTaxRate;
    }
}
