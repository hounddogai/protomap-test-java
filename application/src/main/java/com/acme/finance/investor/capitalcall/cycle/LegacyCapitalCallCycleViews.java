package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCapitalCallCycleViews {
    private LegacyCapitalCallCycleViews() {}

    public static LegacyCapitalCallCycleView toLegacyCapitalCallCycleView(LegacyCapitalCallCycle item) {
        return new LegacyCapitalCallCycleView(
                item.getCode(),
                item.getName(),
                item.getRegion(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getEntityCode(), 80),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCapitalCallCycleView> toLegacyCapitalCallCycleViews(List<LegacyCapitalCallCycle> items) {
        List<LegacyCapitalCallCycleView> views = new ArrayList<>();
        for (LegacyCapitalCallCycle item : items) {
            views.add(toLegacyCapitalCallCycleView(item));
        }
        return views;
    }

    public static double sumLegacyCapitalCallCycleView(LegacyCapitalCallCycleView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedVersion + (double) parsedExpiresAt + parsedScore;
    }
}
