package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionRuleViews {
    private ProvisionRuleViews() {}

    public static ProvisionRuleView toProvisionRuleView(ProvisionRule item) {
        return new ProvisionRuleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionRuleView> toProvisionRuleViews(List<ProvisionRule> items) {
        List<ProvisionRuleView> views = new ArrayList<>();
        for (ProvisionRule item : items) {
            views.add(toProvisionRuleView(item));
        }
        return views;
    }

    public static double sumProvisionRuleView(ProvisionRuleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedTaxRate;
    }
}
