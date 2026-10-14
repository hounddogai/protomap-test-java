package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractCycleAdjuster(double step) implements ContractCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
