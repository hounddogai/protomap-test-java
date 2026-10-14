package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public final class TieredAccrualManifestRules {
    private TieredAccrualManifestRules() {}

    public static TieredAccrualManifestValidator defaultTieredAccrualManifestValidator() {
        return new TieredAccrualManifestValidator(
                new ArrayList<>(List.of(
                        new TieredAccrualManifestAllowedGlAccountRule(new ArrayList<>()),
                        new TieredAccrualManifestMinimumRangeRule(6.8, 3915.9),
                        new TieredAccrualManifestCounterpartyLengthRule(3600),
                        new TieredAccrualManifestRequiredCounterpartyRule("tiered accrual manifest needs this field"),
                        new TieredAccrualManifestCodePrefixRule("OPS"))));
    }
}
