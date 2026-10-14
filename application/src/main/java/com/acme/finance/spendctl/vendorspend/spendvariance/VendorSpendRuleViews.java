package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendRuleViews {
    private VendorSpendRuleViews() {}

    public static VendorSpendRuleView toVendorSpendRuleView(VendorSpendRule item) {
        return new VendorSpendRuleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendRuleView> toVendorSpendRuleViews(List<VendorSpendRule> items) {
        List<VendorSpendRuleView> views = new ArrayList<>();
        for (VendorSpendRule item : items) {
            views.add(toVendorSpendRuleView(item));
        }
        return views;
    }

    public static double sumVendorSpendRuleView(VendorSpendRuleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedInterestRate + parsedTaxRate + (double) parsedRevision;
    }
}
