package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPolicyBreachForecastViews {
    private LenientPolicyBreachForecastViews() {}

    public static LenientPolicyBreachForecastView toLenientPolicyBreachForecastView(LenientPolicyBreachForecast item) {
        return new LenientPolicyBreachForecastView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getChecksum(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientPolicyBreachForecastView> toLenientPolicyBreachForecastViews(List<LenientPolicyBreachForecast> items) {
        List<LenientPolicyBreachForecastView> views = new ArrayList<>();
        for (LenientPolicyBreachForecast item : items) {
            views.add(toLenientPolicyBreachForecastView(item));
        }
        return views;
    }

    public static double sumLenientPolicyBreachForecastView(LenientPolicyBreachForecastView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedCreatedAt + (double) parsedWindowDays + parsedCost;
    }
}
