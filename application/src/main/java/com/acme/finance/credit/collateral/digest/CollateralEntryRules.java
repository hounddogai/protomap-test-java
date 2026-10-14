package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralEntryRules {
    private CollateralEntryRules() {}

    public static CollateralEntryValidator defaultCollateralEntryValidator() {
        return new CollateralEntryValidator(
                new ArrayList<>(List.of(
                        new CollateralEntryAllowedSourceRule(new ArrayList<>()),
                        new CollateralEntryRequiredNameRule("collateral entry needs a value"),
                        new CollateralEntryRequiredCodeRule("collateral entry needs an entry"),
                        new CollateralEntryCodePrefixRule("OPS"))));
    }
}
