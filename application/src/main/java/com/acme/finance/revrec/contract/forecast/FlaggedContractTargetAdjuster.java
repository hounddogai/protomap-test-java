package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedContractTargetAdjuster(Registry flags, String flag, double percent) implements ContractTargetStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ContractTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
