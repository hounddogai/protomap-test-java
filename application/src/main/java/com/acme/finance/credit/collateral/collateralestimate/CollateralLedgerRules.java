package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralLedgerRules {
    private CollateralLedgerRules() {}

    public static CollateralLedgerValidator defaultCollateralLedgerValidator() {
        return new CollateralLedgerValidator(
                new ArrayList<>(List.of(
                        new CollateralLedgerRequiredNameRule("collateral ledger needs this field"),
                        new CollateralLedgerCodePrefixRule("REF"),
                        new CollateralLedgerGraceDaysRangeRule(120, 86400),
                        new CollateralLedgerPinnedGuardRule(3.2),
                        new CollateralLedgerRequiredCodeRule("collateral ledger needs a value"),
                        new CollateralLedgerCodeLengthRule(255))));
    }
}
