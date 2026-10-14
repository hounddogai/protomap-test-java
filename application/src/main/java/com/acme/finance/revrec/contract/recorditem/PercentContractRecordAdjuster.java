package com.acme.finance.revrec.contract.recorditem;

public record PercentContractRecordAdjuster(double percent) implements ContractRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
