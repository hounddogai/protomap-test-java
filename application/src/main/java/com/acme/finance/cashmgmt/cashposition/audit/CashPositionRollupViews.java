package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionRollupViews {
    private CashPositionRollupViews() {}

    public static CashPositionRollupView toCashPositionRollupView(CashPositionRollup item) {
        return new CashPositionRollupView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getLocale(), 80),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getTimezone(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionRollupView> toCashPositionRollupViews(List<CashPositionRollup> items) {
        List<CashPositionRollupView> views = new ArrayList<>();
        for (CashPositionRollup item : items) {
            views.add(toCashPositionRollupView(item));
        }
        return views;
    }

    public static double sumCashPositionRollupView(CashPositionRollupView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedLimit;
    }
}
