package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachTargetViews {
    private LimitBreachTargetViews() {}

    public static LimitBreachTargetView toLimitBreachTargetView(LimitBreachTarget item) {
        return new LimitBreachTargetView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCounterparty(), 120),
                Integer.toString(item.getRetries()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachTargetView> toLimitBreachTargetViews(List<LimitBreachTarget> items) {
        List<LimitBreachTargetView> views = new ArrayList<>();
        for (LimitBreachTarget item : items) {
            views.add(toLimitBreachTargetView(item));
        }
        return views;
    }

    public static double sumLimitBreachTargetView(LimitBreachTargetView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedRetries + parsedRate + (double) parsedPriority;
    }
}
