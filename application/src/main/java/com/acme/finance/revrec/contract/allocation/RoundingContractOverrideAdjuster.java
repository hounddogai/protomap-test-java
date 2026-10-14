package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractOverrideAdjuster(double step) implements ContractOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
