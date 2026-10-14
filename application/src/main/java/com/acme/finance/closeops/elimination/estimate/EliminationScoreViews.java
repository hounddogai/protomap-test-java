package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationScoreViews {
    private EliminationScoreViews() {}

    public static EliminationScoreView toEliminationScoreView(EliminationScore item) {
        return new EliminationScoreView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCostCenter(),
                Integer.toString(item.getTenorDays()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationScoreView> toEliminationScoreViews(List<EliminationScore> items) {
        List<EliminationScoreView> views = new ArrayList<>();
        for (EliminationScore item : items) {
            views.add(toEliminationScoreView(item));
        }
        return views;
    }

    public static double sumEliminationScoreView(EliminationScoreView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedExposure + parsedTaxRate + (double) parsedTenorDays;
    }
}
