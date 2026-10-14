package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnBudgetViews {
    private TaxReturnBudgetViews() {}

    public static TaxReturnBudgetView toTaxReturnBudgetView(TaxReturnBudget item) {
        return new TaxReturnBudgetView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 64),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getEntityCode(),
                Text.truncate(item.getCategory(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnBudgetView> toTaxReturnBudgetViews(List<TaxReturnBudget> items) {
        List<TaxReturnBudgetView> views = new ArrayList<>();
        for (TaxReturnBudget item : items) {
            views.add(toTaxReturnBudgetView(item));
        }
        return views;
    }

    public static double sumTaxReturnBudgetView(TaxReturnBudgetView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedCreatedAt + parsedWeight + parsedScore;
    }
}
