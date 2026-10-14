package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionBudgetViews {
    private ProvisionBudgetViews() {}

    public static ProvisionBudgetView toProvisionBudgetView(ProvisionBudget item) {
        return new ProvisionBudgetView(
                item.getCode(),
                item.getName(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getCountry(), 80),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getRegion(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionBudgetView> toProvisionBudgetViews(List<ProvisionBudget> items) {
        List<ProvisionBudgetView> views = new ArrayList<>();
        for (ProvisionBudget item : items) {
            views.add(toProvisionBudgetView(item));
        }
        return views;
    }

    public static double sumProvisionBudgetView(ProvisionBudgetView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedFxRate + (double) parsedCreatedAt + (double) parsedStartsAt;
    }
}
