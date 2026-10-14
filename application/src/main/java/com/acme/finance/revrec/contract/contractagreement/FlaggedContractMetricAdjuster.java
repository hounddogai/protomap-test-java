package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedContractMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements ContractMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ContractMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
