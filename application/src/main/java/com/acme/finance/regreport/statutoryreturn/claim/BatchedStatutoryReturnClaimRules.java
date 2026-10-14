package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public final class BatchedStatutoryReturnClaimRules {
    private BatchedStatutoryReturnClaimRules() {}

    public static BatchedStatutoryReturnClaimValidator defaultBatchedStatutoryReturnClaimValidator() {
        return new BatchedStatutoryReturnClaimValidator(
                new ArrayList<>(List.of(
                        new BatchedStatutoryReturnClaimCodePrefixRule("Q"),
                        new BatchedStatutoryReturnClaimRequiredCurrencyRule("batched statutory return claim needs this field"),
                        new BatchedStatutoryReturnClaimRequiredCostCenterRule("batched statutory return claim needs this field"),
                        new BatchedStatutoryReturnClaimAllowedCurrencyRule(new ArrayList<>(List.of("tiered"))))));
    }
}
