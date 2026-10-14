package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractMetricViews {
    private ContractMetricViews() {}

    public static ContractMetricView toContractMetricView(ContractMetric item) {
        return new ContractMetricView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getEntityCode(),
                item.getCounterparty(),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getChannel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getGlAccount(),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractMetricView> toContractMetricViews(List<ContractMetric> items) {
        List<ContractMetricView> views = new ArrayList<>();
        for (ContractMetric item : items) {
            views.add(toContractMetricView(item));
        }
        return views;
    }

    public static double sumContractMetricView(ContractMetricView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedValueDate + parsedThreshold;
    }
}
