package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRightOfUseTargetViews {
    private AdaptiveRightOfUseTargetViews() {}

    public static AdaptiveRightOfUseTargetView toAdaptiveRightOfUseTargetView(AdaptiveRightOfUseTarget item) {
        return new AdaptiveRightOfUseTargetView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                item.getSummary(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRightOfUseTargetView> toAdaptiveRightOfUseTargetViews(List<AdaptiveRightOfUseTarget> items) {
        List<AdaptiveRightOfUseTargetView> views = new ArrayList<>();
        for (AdaptiveRightOfUseTarget item : items) {
            views.add(toAdaptiveRightOfUseTargetView(item));
        }
        return views;
    }

    public static double sumAdaptiveRightOfUseTargetView(AdaptiveRightOfUseTargetView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedAmount + (double) parsedCreatedAt + parsedTaxRate;
    }
}
