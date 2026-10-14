package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractQuotaViews {
    private ContractQuotaViews() {}

    public static ContractQuotaView toContractQuotaView(ContractQuota item) {
        return new ContractQuotaView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractQuotaView> toContractQuotaViews(List<ContractQuota> items) {
        List<ContractQuotaView> views = new ArrayList<>();
        for (ContractQuota item : items) {
            views.add(toContractQuotaView(item));
        }
        return views;
    }

    public static double sumContractQuotaView(ContractQuotaView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedCreatedAt + parsedScore + parsedRatio;
    }
}
