package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractRecordAdjuster(double step) implements ContractRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
