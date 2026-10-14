package com.acme.finance.regreport.validation.validationrequest;

public record ValidationAllocationAmountOffsetAdjuster(double weight) implements ValidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ValidationAllocation item, double value) {
        return value + item.getAmount() * weight;
    }
}
