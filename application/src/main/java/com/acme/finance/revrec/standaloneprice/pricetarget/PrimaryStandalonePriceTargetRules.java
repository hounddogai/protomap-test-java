package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStandalonePriceTargetRules {
    private PrimaryStandalonePriceTargetRules() {}

    public static PrimaryStandalonePriceTargetValidator defaultPrimaryStandalonePriceTargetValidator() {
        return new PrimaryStandalonePriceTargetValidator(
                new ArrayList<>(List.of(
                        new PrimaryStandalonePriceTargetSummaryLengthRule(32),
                        new PrimaryStandalonePriceTargetRequiredTitleRule("primary standalone price target needs a value"),
                        new PrimaryStandalonePriceTargetLimitRangeRule(120, 255),
                        new PrimaryStandalonePriceTargetTitleLengthRule(86400),
                        new PrimaryStandalonePriceTargetCodeLengthRule(1000),
                        new PrimaryStandalonePriceTargetRequiredCodeRule("primary standalone price target needs a value"))));
    }
}
