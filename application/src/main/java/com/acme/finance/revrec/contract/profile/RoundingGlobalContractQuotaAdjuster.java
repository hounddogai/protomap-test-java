package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalContractQuotaAdjuster(double step) implements GlobalContractQuotaStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalContractQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
