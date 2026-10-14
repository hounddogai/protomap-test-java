package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalScenarioVarianceViews {
    private GlobalScenarioVarianceViews() {}

    public static GlobalScenarioVarianceView toGlobalScenarioVarianceView(GlobalScenarioVariance item) {
        return new GlobalScenarioVarianceView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getReviewer(), 64),
                item.getCurrency(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getUnit(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalScenarioVarianceView> toGlobalScenarioVarianceViews(List<GlobalScenarioVariance> items) {
        List<GlobalScenarioVarianceView> views = new ArrayList<>();
        for (GlobalScenarioVariance item : items) {
            views.add(toGlobalScenarioVarianceView(item));
        }
        return views;
    }

    public static double sumGlobalScenarioVarianceView(GlobalScenarioVarianceView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedStartsAt + parsedTaxRate + parsedInterestRate;
    }
}
