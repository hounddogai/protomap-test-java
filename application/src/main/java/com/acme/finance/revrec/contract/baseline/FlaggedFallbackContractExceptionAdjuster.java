package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackContractExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackContractExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackContractException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
