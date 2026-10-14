package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public final class TieredTaxLotTierRules {
    private TieredTaxLotTierRules() {}

    public static TieredTaxLotTierValidator defaultTieredTaxLotTierValidator() {
        return new TieredTaxLotTierValidator(
                new ArrayList<>(List.of(
                        new TieredTaxLotTierMarginRangeRule(1.5, 2774.0),
                        new TieredTaxLotTierLocaleLengthRule(32),
                        new TieredTaxLotTierCodePrefixRule("ACM"),
                        new TieredTaxLotTierRequiredCodeRule("tiered tax lot tier needs an entry"),
                        new TieredTaxLotTierCodeLengthRule(64))));
    }
}
