package com.acme.finance.revrec.contract.baseline;

public record MinimumFallbackContractExceptionAdjuster(double minimum) implements FallbackContractExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackContractException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
