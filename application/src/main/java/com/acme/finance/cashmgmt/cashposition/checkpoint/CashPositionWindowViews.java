package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionWindowViews {
    private CashPositionWindowViews() {}

    public static CashPositionWindowView toCashPositionWindowView(CashPositionWindow item) {
        return new CashPositionWindowView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionWindowView> toCashPositionWindowViews(List<CashPositionWindow> items) {
        List<CashPositionWindowView> views = new ArrayList<>();
        for (CashPositionWindow item : items) {
            views.add(toCashPositionWindowView(item));
        }
        return views;
    }

    public static double sumCashPositionWindowView(CashPositionWindowView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedPriority + (double) parsedTenorDays + (double) parsedWindowDays;
    }
}
