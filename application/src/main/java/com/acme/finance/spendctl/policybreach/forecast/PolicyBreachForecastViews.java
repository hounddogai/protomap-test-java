package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachForecastViews {
    private PolicyBreachForecastViews() {}

    public static PolicyBreachForecastView toPolicyBreachForecastView(PolicyBreachForecast item) {
        return new PolicyBreachForecastView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getOwnerId(),
                item.getUnit(),
                Text.truncate(item.getGlAccount(), 40),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachForecastView> toPolicyBreachForecastViews(List<PolicyBreachForecast> items) {
        List<PolicyBreachForecastView> views = new ArrayList<>();
        for (PolicyBreachForecast item : items) {
            views.add(toPolicyBreachForecastView(item));
        }
        return views;
    }

    public static double sumPolicyBreachForecastView(PolicyBreachForecastView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedDiscount + (double) parsedExpiresAt + (double) parsedUpdatedAt;
    }
}
