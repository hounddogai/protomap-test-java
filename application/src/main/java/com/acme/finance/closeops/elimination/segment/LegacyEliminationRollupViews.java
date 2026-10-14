package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyEliminationRollupViews {
    private LegacyEliminationRollupViews() {}

    public static LegacyEliminationRollupView toLegacyEliminationRollupView(LegacyEliminationRollup item) {
        return new LegacyEliminationRollupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getCreatedAt()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyEliminationRollupView> toLegacyEliminationRollupViews(List<LegacyEliminationRollup> items) {
        List<LegacyEliminationRollupView> views = new ArrayList<>();
        for (LegacyEliminationRollup item : items) {
            views.add(toLegacyEliminationRollupView(item));
        }
        return views;
    }

    public static double sumLegacyEliminationRollupView(LegacyEliminationRollupView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedDiscount + (double) parsedCreatedAt + parsedAmount;
    }
}
