package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultExposureBudgetViews {
    private DefaultExposureBudgetViews() {}

    public static DefaultExposureBudgetView toDefaultExposureBudgetView(DefaultExposureBudget item) {
        return new DefaultExposureBudgetView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultExposureBudgetView> toDefaultExposureBudgetViews(List<DefaultExposureBudget> items) {
        List<DefaultExposureBudgetView> views = new ArrayList<>();
        for (DefaultExposureBudget item : items) {
            views.add(toDefaultExposureBudgetView(item));
        }
        return views;
    }

    public static double sumDefaultExposureBudgetView(DefaultExposureBudgetView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedBudget + (double) parsedCreatedAt + (double) parsedRetries;
    }
}
