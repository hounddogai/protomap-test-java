package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredContractQuotaAdjuster(double step) implements TieredContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredContractQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
