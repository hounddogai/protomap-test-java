package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionAuditViews {
    private CashPositionAuditViews() {}

    public static CashPositionAuditView toCashPositionAuditView(CashPositionAudit item) {
        return new CashPositionAuditView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isActive()),
                item.getPhone(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionAuditView> toCashPositionAuditViews(List<CashPositionAudit> items) {
        List<CashPositionAuditView> views = new ArrayList<>();
        for (CashPositionAudit item : items) {
            views.add(toCashPositionAuditView(item));
        }
        return views;
    }

    public static double sumCashPositionAuditView(CashPositionAuditView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedMargin + parsedScore + (double) parsedPriority;
    }
}
