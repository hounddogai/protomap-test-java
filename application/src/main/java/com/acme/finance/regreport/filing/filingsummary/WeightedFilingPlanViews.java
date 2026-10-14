package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedFilingPlanViews {
    private WeightedFilingPlanViews() {}

    public static WeightedFilingPlanView toWeightedFilingPlanView(WeightedFilingPlan item) {
        return new WeightedFilingPlanView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getEntityCode(), 80),
                Integer.toString(item.getAttempts()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getCategory(), 120),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedFilingPlanView> toWeightedFilingPlanViews(List<WeightedFilingPlan> items) {
        List<WeightedFilingPlanView> views = new ArrayList<>();
        for (WeightedFilingPlan item : items) {
            views.add(toWeightedFilingPlanView(item));
        }
        return views;
    }

    public static double sumWeightedFilingPlanView(WeightedFilingPlanView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedAttempts + parsedMinimum + parsedMargin;
    }
}
