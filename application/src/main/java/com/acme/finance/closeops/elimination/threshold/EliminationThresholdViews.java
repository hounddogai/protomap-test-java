package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationThresholdViews {
    private EliminationThresholdViews() {}

    public static EliminationThresholdView toEliminationThresholdView(EliminationThreshold item) {
        return new EliminationThresholdView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Text.truncate(item.getPhone(), 80),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationThresholdView> toEliminationThresholdViews(List<EliminationThreshold> items) {
        List<EliminationThresholdView> views = new ArrayList<>();
        for (EliminationThreshold item : items) {
            views.add(toEliminationThresholdView(item));
        }
        return views;
    }

    public static double sumEliminationThresholdView(EliminationThresholdView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedQuantity + (double) parsedStartsAt + parsedCost;
    }
}
