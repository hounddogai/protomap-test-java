package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientTaxLotAdjustmentViews {
    private LenientTaxLotAdjustmentViews() {}

    public static LenientTaxLotAdjustmentView toLenientTaxLotAdjustmentView(LenientTaxLotAdjustment item) {
        return new LenientTaxLotAdjustmentView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isActive()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientTaxLotAdjustmentView> toLenientTaxLotAdjustmentViews(List<LenientTaxLotAdjustment> items) {
        List<LenientTaxLotAdjustmentView> views = new ArrayList<>();
        for (LenientTaxLotAdjustment item : items) {
            views.add(toLenientTaxLotAdjustmentView(item));
        }
        return views;
    }

    public static double sumLenientTaxLotAdjustmentView(LenientTaxLotAdjustmentView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedPrincipal + parsedDiscount;
    }
}
