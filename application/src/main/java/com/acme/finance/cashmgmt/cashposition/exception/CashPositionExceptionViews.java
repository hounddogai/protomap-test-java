package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionExceptionViews {
    private CashPositionExceptionViews() {}

    public static CashPositionExceptionView toCashPositionExceptionView(CashPositionException item) {
        return new CashPositionExceptionView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getTitle(), 40),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionExceptionView> toCashPositionExceptionViews(List<CashPositionException> items) {
        List<CashPositionExceptionView> views = new ArrayList<>();
        for (CashPositionException item : items) {
            views.add(toCashPositionExceptionView(item));
        }
        return views;
    }

    public static double sumCashPositionExceptionView(CashPositionExceptionView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedDiscount + parsedBudget + parsedAmount;
    }
}
