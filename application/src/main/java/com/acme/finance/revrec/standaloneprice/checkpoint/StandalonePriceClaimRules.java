package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceClaimRules {
    private StandalonePriceClaimRules() {}

    public static StandalonePriceClaimValidator defaultStandalonePriceClaimValidator() {
        return new StandalonePriceClaimValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceClaimAllowedCodeRule(new ArrayList<>(List.of("adaptive", "weighted"))),
                        new StandalonePriceClaimLabelLengthRule(80),
                        new StandalonePriceClaimRequiredLedgerCodeRule("standalone price claim needs a value"),
                        new StandalonePriceClaimRequiredCodeRule("standalone price claim needs a value"),
                        new StandalonePriceClaimWeightRangeRule(6.1, 2336.7),
                        new StandalonePriceClaimSegmentLengthRule(3600))));
    }
}
