package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalEliminationRuleViews {
    private SeasonalEliminationRuleViews() {}

    public static SeasonalEliminationRuleView toSeasonalEliminationRuleView(SeasonalEliminationRule item) {
        return new SeasonalEliminationRuleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getFiscalPeriod(), 40),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalEliminationRuleView> toSeasonalEliminationRuleViews(List<SeasonalEliminationRule> items) {
        List<SeasonalEliminationRuleView> views = new ArrayList<>();
        for (SeasonalEliminationRule item : items) {
            views.add(toSeasonalEliminationRuleView(item));
        }
        return views;
    }

    public static double sumSeasonalEliminationRuleView(SeasonalEliminationRuleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedInterestRate + (double) parsedLimit;
    }
}
