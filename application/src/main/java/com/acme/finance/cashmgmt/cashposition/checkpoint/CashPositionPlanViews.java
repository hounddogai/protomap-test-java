package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionPlanViews {
    private CashPositionPlanViews() {}

    public static CashPositionPlanView toCashPositionPlanView(CashPositionPlan item) {
        return new CashPositionPlanView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                item.getCostCenter(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionPlanView> toCashPositionPlanViews(List<CashPositionPlan> items) {
        List<CashPositionPlanView> views = new ArrayList<>();
        for (CashPositionPlan item : items) {
            views.add(toCashPositionPlanView(item));
        }
        return views;
    }

    public static double sumCashPositionPlanView(CashPositionPlanView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedScore + (double) parsedLimit + parsedFloorValue;
    }
}
