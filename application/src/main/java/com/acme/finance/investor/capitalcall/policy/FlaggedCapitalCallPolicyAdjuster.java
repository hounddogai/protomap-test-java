package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCapitalCallPolicyAdjuster(
        Registry flags,
        String flag,
        double percent) implements CapitalCallPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CapitalCallPolicy item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
