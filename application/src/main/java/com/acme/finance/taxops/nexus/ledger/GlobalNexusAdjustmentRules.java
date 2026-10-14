package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusAdjustmentRules {
    private GlobalNexusAdjustmentRules() {}

    public static GlobalNexusAdjustmentValidator defaultGlobalNexusAdjustmentValidator() {
        return new GlobalNexusAdjustmentValidator(
                new ArrayList<>(List.of(
                        new GlobalNexusAdjustmentRequiredLedgerCodeRule("global nexus adjustment needs a value"),
                        new GlobalNexusAdjustmentAllowedFiscalPeriodRule(new ArrayList<>()),
                        new GlobalNexusAdjustmentCodePrefixRule("Q"),
                        new GlobalNexusAdjustmentNameLengthRule(32))));
    }
}
