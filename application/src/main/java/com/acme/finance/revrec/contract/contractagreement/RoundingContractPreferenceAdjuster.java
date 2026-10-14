package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractPreferenceAdjuster(double step) implements ContractPreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
