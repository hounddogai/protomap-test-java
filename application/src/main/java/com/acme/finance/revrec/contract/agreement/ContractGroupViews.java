package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractGroupViews {
    private ContractGroupViews() {}

    public static ContractGroupView toContractGroupView(ContractGroup item) {
        return new ContractGroupView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractGroupView> toContractGroupViews(List<ContractGroup> items) {
        List<ContractGroupView> views = new ArrayList<>();
        for (ContractGroup item : items) {
            views.add(toContractGroupView(item));
        }
        return views;
    }

    public static double sumContractGroupView(ContractGroupView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedTaxRate + parsedDiscount;
    }
}
