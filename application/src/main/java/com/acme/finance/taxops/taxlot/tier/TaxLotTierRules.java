package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotTierRules {
    private TaxLotTierRules() {}

    public static TaxLotTierValidator defaultTaxLotTierValidator() {
        return new TaxLotTierValidator(
                new ArrayList<>(List.of(
                        new TaxLotTierRequiredChannelRule("tax lot tier needs an entry"),
                        new TaxLotTierSegmentLengthRule(120),
                        new TaxLotTierCodePrefixRule("X"),
                        new TaxLotTierTitleLengthRule(120),
                        new TaxLotTierRequiredCodeRule("tax lot tier needs this field"))));
    }
}
