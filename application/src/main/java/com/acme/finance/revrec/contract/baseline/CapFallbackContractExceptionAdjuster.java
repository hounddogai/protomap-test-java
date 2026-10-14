package com.acme.finance.revrec.contract.baseline;

public record CapFallbackContractExceptionAdjuster(double cap) implements FallbackContractExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackContractException item, double value) {
        return Math.min(value, cap);
    }
}
