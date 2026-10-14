package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedStandalonePriceClaimRules {
    private BatchedStandalonePriceClaimRules() {}

    public static BatchedStandalonePriceClaimValidator defaultBatchedStandalonePriceClaimValidator() {
        return new BatchedStandalonePriceClaimValidator(
                new ArrayList<>(List.of(
                        new BatchedStandalonePriceClaimDescriptionLengthRule(80),
                        new BatchedStandalonePriceClaimCodePrefixRule("REF"),
                        new BatchedStandalonePriceClaimAllowedCodeRule(new ArrayList<>(List.of("rolling", "default"))))));
    }
}
