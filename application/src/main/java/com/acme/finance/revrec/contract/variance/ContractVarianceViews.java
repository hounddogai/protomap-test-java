package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractVarianceViews {
    private ContractVarianceViews() {}

    public static ContractVarianceView toContractVarianceView(ContractVariance item) {
        return new ContractVarianceView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCapacity()),
                item.getCostCenter(),
                Integer.toString(item.getVersion()),
                item.getSource(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractVarianceView> toContractVarianceViews(List<ContractVariance> items) {
        List<ContractVarianceView> views = new ArrayList<>();
        for (ContractVariance item : items) {
            views.add(toContractVarianceView(item));
        }
        return views;
    }

    public static double sumContractVarianceView(ContractVarianceView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedLimit + (double) parsedExpiresAt + (double) parsedWindowDays;
    }
}
