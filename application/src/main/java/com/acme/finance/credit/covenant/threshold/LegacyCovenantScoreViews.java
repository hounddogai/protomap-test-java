package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCovenantScoreViews {
    private LegacyCovenantScoreViews() {}

    public static LegacyCovenantScoreView toLegacyCovenantScoreView(LegacyCovenantScore item) {
        return new LegacyCovenantScoreView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getLocale(), 40),
                item.getNotes(),
                Integer.toString(item.getTenorDays()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCovenantScoreView> toLegacyCovenantScoreViews(List<LegacyCovenantScore> items) {
        List<LegacyCovenantScoreView> views = new ArrayList<>();
        for (LegacyCovenantScore item : items) {
            views.add(toLegacyCovenantScoreView(item));
        }
        return views;
    }

    public static double sumLegacyCovenantScoreView(LegacyCovenantScoreView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedPriority + (double) parsedTenorDays + parsedBudget;
    }
}
