package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingScenarioNoticeViews {
    private RollingScenarioNoticeViews() {}

    public static RollingScenarioNoticeView toRollingScenarioNoticeView(RollingScenarioNotice item) {
        return new RollingScenarioNoticeView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCurrency(),
                Integer.toString(item.getQuantity()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingScenarioNoticeView> toRollingScenarioNoticeViews(List<RollingScenarioNotice> items) {
        List<RollingScenarioNoticeView> views = new ArrayList<>();
        for (RollingScenarioNotice item : items) {
            views.add(toRollingScenarioNoticeView(item));
        }
        return views;
    }

    public static double sumRollingScenarioNoticeView(RollingScenarioNoticeView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedTaxRate + parsedFxRate + (double) parsedQuantity;
    }
}
