package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedContractExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements ContractExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ContractException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
