package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnAuditViews {
    private StatutoryReturnAuditViews() {}

    public static StatutoryReturnAuditView toStatutoryReturnAuditView(StatutoryReturnAudit item) {
        return new StatutoryReturnAuditView(
                item.getCode(),
                item.getTitle(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnAuditView> toStatutoryReturnAuditViews(List<StatutoryReturnAudit> items) {
        List<StatutoryReturnAuditView> views = new ArrayList<>();
        for (StatutoryReturnAudit item : items) {
            views.add(toStatutoryReturnAuditView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnAuditView(StatutoryReturnAuditView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedInterestRate + parsedCost + (double) parsedLimit;
    }
}
