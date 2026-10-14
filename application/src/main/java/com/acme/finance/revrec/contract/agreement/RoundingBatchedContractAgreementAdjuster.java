package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedContractAgreementAdjuster(double step) implements BatchedContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedContractAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
