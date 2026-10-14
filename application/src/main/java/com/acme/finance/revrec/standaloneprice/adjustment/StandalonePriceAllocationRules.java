package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceAllocationRules {
    private StandalonePriceAllocationRules() {}

    public static StandalonePriceAllocationValidator defaultStandalonePriceAllocationValidator() {
        return new StandalonePriceAllocationValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceAllocationCodeLengthRule(86400),
                        new StandalonePriceAllocationSummaryLengthRule(64),
                        new StandalonePriceAllocationCodePrefixRule("REF"))));
    }
}
