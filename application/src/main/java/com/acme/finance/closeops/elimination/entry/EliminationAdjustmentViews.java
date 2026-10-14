package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationAdjustmentViews {
    private EliminationAdjustmentViews() {}

    public static EliminationAdjustmentView toEliminationAdjustmentView(EliminationAdjustment item) {
        return new EliminationAdjustmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationAdjustmentView> toEliminationAdjustmentViews(List<EliminationAdjustment> items) {
        List<EliminationAdjustmentView> views = new ArrayList<>();
        for (EliminationAdjustment item : items) {
            views.add(toEliminationAdjustmentView(item));
        }
        return views;
    }

    public static double sumEliminationAdjustmentView(EliminationAdjustmentView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedMargin + parsedMaximum + (double) parsedUpdatedAt;
    }
}
