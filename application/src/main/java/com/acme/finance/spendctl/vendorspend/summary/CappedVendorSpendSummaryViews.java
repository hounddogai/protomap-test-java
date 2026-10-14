package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedVendorSpendSummaryViews {
    private CappedVendorSpendSummaryViews() {}

    public static CappedVendorSpendSummaryView toCappedVendorSpendSummaryView(CappedVendorSpendSummary item) {
        return new CappedVendorSpendSummaryView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedVendorSpendSummaryView> toCappedVendorSpendSummaryViews(List<CappedVendorSpendSummary> items) {
        List<CappedVendorSpendSummaryView> views = new ArrayList<>();
        for (CappedVendorSpendSummary item : items) {
            views.add(toCappedVendorSpendSummaryView(item));
        }
        return views;
    }

    public static double sumCappedVendorSpendSummaryView(CappedVendorSpendSummaryView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}
