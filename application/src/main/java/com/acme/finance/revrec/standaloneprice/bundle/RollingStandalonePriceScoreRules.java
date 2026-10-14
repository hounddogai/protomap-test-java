package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public final class RollingStandalonePriceScoreRules {
    private RollingStandalonePriceScoreRules() {}

    public static RollingStandalonePriceScoreValidator defaultRollingStandalonePriceScoreValidator() {
        return new RollingStandalonePriceScoreValidator(
                new ArrayList<>(List.of(
                        new RollingStandalonePriceScoreAllowedLedgerCodeRule(new ArrayList<>()),
                        new RollingStandalonePriceScorePinnedGuardRule(80),
                        new RollingStandalonePriceScoreCodePrefixRule("OPS"))));
    }
}
