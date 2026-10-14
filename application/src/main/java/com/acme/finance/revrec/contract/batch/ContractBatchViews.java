package com.acme.finance.revrec.contract.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractBatchViews {
    private ContractBatchViews() {}

    public static ContractBatchView toContractBatchView(ContractBatch item) {
        return new ContractBatchView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getCategory(),
                String.valueOf(item.isPinned()),
                item.getCountry(),
                item.getExternalRef(),
                item.getChannel(),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractBatchView> toContractBatchViews(List<ContractBatch> items) {
        List<ContractBatchView> views = new ArrayList<>();
        for (ContractBatch item : items) {
            views.add(toContractBatchView(item));
        }
        return views;
    }

    public static double sumContractBatchView(ContractBatchView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCost + parsedCeiling;
    }
}
