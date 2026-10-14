package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationRollupViews {
    private EliminationRollupViews() {}

    public static EliminationRollupView toEliminationRollupView(EliminationRollup item) {
        return new EliminationRollupView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getGlAccount(), 80),
                item.getSource(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationRollupView> toEliminationRollupViews(List<EliminationRollup> items) {
        List<EliminationRollupView> views = new ArrayList<>();
        for (EliminationRollup item : items) {
            views.add(toEliminationRollupView(item));
        }
        return views;
    }

    public static double sumEliminationRollupView(EliminationRollupView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedCapacity + (double) parsedWindowDays + parsedBudget;
    }
}
