package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceTargetRules {
    private StandalonePriceTargetRules() {}

    public static StandalonePriceTargetValidator defaultStandalonePriceTargetValidator() {
        return new StandalonePriceTargetValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceTargetDurationMinutesRangeRule(32, 1000),
                        new StandalonePriceTargetCodePrefixRule("REF"),
                        new StandalonePriceTargetRequiredRegionRule("standalone price target needs an entry"))));
    }
}
