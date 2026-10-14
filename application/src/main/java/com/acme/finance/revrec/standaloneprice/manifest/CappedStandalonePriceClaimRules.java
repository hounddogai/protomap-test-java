package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;

public final class CappedStandalonePriceClaimRules {
    private CappedStandalonePriceClaimRules() {}

    public static CappedStandalonePriceClaimValidator defaultCappedStandalonePriceClaimValidator() {
        return new CappedStandalonePriceClaimValidator(
                new ArrayList<>(List.of(
                        new CappedStandalonePriceClaimNameLengthRule(1000),
                        new CappedStandalonePriceClaimRequiredTimezoneRule("capped standalone price claim needs a value"),
                        new CappedStandalonePriceClaimDiscountRangeRule(4.5, 1170.9))));
    }
}
