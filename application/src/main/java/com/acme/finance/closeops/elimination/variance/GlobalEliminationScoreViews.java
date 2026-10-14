package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalEliminationScoreViews {
    private GlobalEliminationScoreViews() {}

    public static GlobalEliminationScoreView toGlobalEliminationScoreView(GlobalEliminationScore item) {
        return new GlobalEliminationScoreView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalEliminationScoreView> toGlobalEliminationScoreViews(List<GlobalEliminationScore> items) {
        List<GlobalEliminationScoreView> views = new ArrayList<>();
        for (GlobalEliminationScore item : items) {
            views.add(toGlobalEliminationScoreView(item));
        }
        return views;
    }

    public static double sumGlobalEliminationScoreView(GlobalEliminationScoreView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedRate + parsedRatio + parsedCeiling;
    }
}
