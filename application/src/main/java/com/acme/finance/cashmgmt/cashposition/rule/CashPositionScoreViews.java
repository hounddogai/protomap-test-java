package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionScoreViews {
    private CashPositionScoreViews() {}

    public static CashPositionScoreView toCashPositionScoreView(CashPositionScore item) {
        return new CashPositionScoreView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getSource(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionScoreView> toCashPositionScoreViews(List<CashPositionScore> items) {
        List<CashPositionScoreView> views = new ArrayList<>();
        for (CashPositionScore item : items) {
            views.add(toCashPositionScoreView(item));
        }
        return views;
    }

    public static double sumCashPositionScoreView(CashPositionScoreView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedRate + parsedFloorValue + parsedFxRate;
    }
}
