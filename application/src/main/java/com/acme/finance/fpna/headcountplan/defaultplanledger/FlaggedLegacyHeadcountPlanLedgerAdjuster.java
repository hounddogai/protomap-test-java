package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyHeadcountPlanLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyHeadcountPlanLedgerStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyHeadcountPlanLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
