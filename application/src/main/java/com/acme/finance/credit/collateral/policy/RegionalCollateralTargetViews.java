package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCollateralTargetViews {
    private RegionalCollateralTargetViews() {}

    public static RegionalCollateralTargetView toRegionalCollateralTargetView(RegionalCollateralTarget item) {
        return new RegionalCollateralTargetView(
                item.getCode(),
                item.getName(),
                item.getSource(),
                String.valueOf(item.isPinned()),
                item.getInvoiceRef(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCollateralTargetView> toRegionalCollateralTargetViews(List<RegionalCollateralTarget> items) {
        List<RegionalCollateralTargetView> views = new ArrayList<>();
        for (RegionalCollateralTarget item : items) {
            views.add(toRegionalCollateralTargetView(item));
        }
        return views;
    }

    public static double sumRegionalCollateralTargetView(RegionalCollateralTargetView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
