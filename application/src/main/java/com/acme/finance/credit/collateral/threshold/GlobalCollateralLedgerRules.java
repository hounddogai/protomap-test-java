package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCollateralLedgerRules {
    private GlobalCollateralLedgerRules() {}

    public static GlobalCollateralLedgerValidator defaultGlobalCollateralLedgerValidator() {
        return new GlobalCollateralLedgerValidator(
                new ArrayList<>(List.of(
                        new GlobalCollateralLedgerChannelLengthRule(120),
                        new GlobalCollateralLedgerRequiredCodeRule("global collateral ledger needs this field"),
                        new GlobalCollateralLedgerRequiredChannelRule("global collateral ledger needs this field"))));
    }
}
