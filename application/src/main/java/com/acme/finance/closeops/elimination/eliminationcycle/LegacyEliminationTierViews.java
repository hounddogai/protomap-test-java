package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyEliminationTierViews {
    private LegacyEliminationTierViews() {}

    public static LegacyEliminationTierView toLegacyEliminationTierView(LegacyEliminationTier item) {
        return new LegacyEliminationTierView(
                item.getCode(),
                item.getName(),
                item.getCostCenter(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyEliminationTierView> toLegacyEliminationTierViews(List<LegacyEliminationTier> items) {
        List<LegacyEliminationTierView> views = new ArrayList<>();
        for (LegacyEliminationTier item : items) {
            views.add(toLegacyEliminationTierView(item));
        }
        return views;
    }

    public static double sumLegacyEliminationTierView(LegacyEliminationTierView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedSequence;
    }
}
