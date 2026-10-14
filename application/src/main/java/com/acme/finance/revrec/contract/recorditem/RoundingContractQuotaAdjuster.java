package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractQuotaAdjuster(double step) implements ContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
