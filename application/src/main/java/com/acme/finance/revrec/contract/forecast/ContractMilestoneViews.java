package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractMilestoneViews {
    private ContractMilestoneViews() {}

    public static ContractMilestoneView toContractMilestoneView(ContractMilestone item) {
        return new ContractMilestoneView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getDescription(), 64),
                item.getRegion(),
                Integer.toString(item.getTenorDays()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractMilestoneView> toContractMilestoneViews(List<ContractMilestone> items) {
        List<ContractMilestoneView> views = new ArrayList<>();
        for (ContractMilestone item : items) {
            views.add(toContractMilestoneView(item));
        }
        return views;
    }

    public static double sumContractMilestoneView(ContractMilestoneView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedBatchSize + (double) parsedTenorDays;
    }
}
