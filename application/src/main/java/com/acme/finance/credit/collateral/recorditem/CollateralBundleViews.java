package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralBundleViews {
    private CollateralBundleViews() {}

    public static CollateralBundleView toCollateralBundleView(CollateralBundle item) {
        return new CollateralBundleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getNotes(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralBundleView> toCollateralBundleViews(List<CollateralBundle> items) {
        List<CollateralBundleView> views = new ArrayList<>();
        for (CollateralBundle item : items) {
            views.add(toCollateralBundleView(item));
        }
        return views;
    }

    public static double sumCollateralBundleView(CollateralBundleView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}
