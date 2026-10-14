package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingRuleViews {
    private FilingRuleViews() {}

    public static FilingRuleView toFilingRuleView(FilingRule item) {
        return new FilingRuleView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getCounterparty(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingRuleView> toFilingRuleViews(List<FilingRule> items) {
        List<FilingRuleView> views = new ArrayList<>();
        for (FilingRule item : items) {
            views.add(toFilingRuleView(item));
        }
        return views;
    }

    public static double sumFilingRuleView(FilingRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedExposure + parsedCost;
    }
}
