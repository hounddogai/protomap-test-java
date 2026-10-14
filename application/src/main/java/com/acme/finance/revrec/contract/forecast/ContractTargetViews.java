package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractTargetViews {
    private ContractTargetViews() {}

    public static ContractTargetView toContractTargetView(ContractTarget item) {
        return new ContractTargetView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getLedgerCode(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractTargetView> toContractTargetViews(List<ContractTarget> items) {
        List<ContractTargetView> views = new ArrayList<>();
        for (ContractTarget item : items) {
            views.add(toContractTargetView(item));
        }
        return views;
    }

    public static double sumContractTargetView(ContractTargetView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRevision + (double) parsedTenorDays + parsedCeiling;
    }
}
