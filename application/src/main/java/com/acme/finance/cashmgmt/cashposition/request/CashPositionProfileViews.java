package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionProfileViews {
    private CashPositionProfileViews() {}

    public static CashPositionProfileView toCashPositionProfileView(CashPositionProfile item) {
        return new CashPositionProfileView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getPhone(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionProfileView> toCashPositionProfileViews(List<CashPositionProfile> items) {
        List<CashPositionProfileView> views = new ArrayList<>();
        for (CashPositionProfile item : items) {
            views.add(toCashPositionProfileView(item));
        }
        return views;
    }

    public static double sumCashPositionProfileView(CashPositionProfileView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedMinimum + (double) parsedWindowDays;
    }
}
