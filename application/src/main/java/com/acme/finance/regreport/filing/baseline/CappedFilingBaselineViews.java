package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedFilingBaselineViews {
    private CappedFilingBaselineViews() {}

    public static CappedFilingBaselineView toCappedFilingBaselineView(CappedFilingBaseline item) {
        return new CappedFilingBaselineView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isArchived()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedFilingBaselineView> toCappedFilingBaselineViews(List<CappedFilingBaseline> items) {
        List<CappedFilingBaselineView> views = new ArrayList<>();
        for (CappedFilingBaseline item : items) {
            views.add(toCappedFilingBaselineView(item));
        }
        return views;
    }

    public static double sumCappedFilingBaselineView(CappedFilingBaselineView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedPrincipal + (double) parsedLimit + (double) parsedQuantity;
    }
}
