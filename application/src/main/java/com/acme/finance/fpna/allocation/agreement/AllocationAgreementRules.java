package com.acme.finance.fpna.allocation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAgreementRules {
    private AllocationAgreementRules() {}

    public static AllocationAgreementValidator defaultAllocationAgreementValidator() {
        return new AllocationAgreementValidator(
                new ArrayList<>(List.of(
                        new AllocationAgreementRequiredNameRule("allocation agreement needs a value"),
                        new AllocationAgreementScoreRangeRule(1.7, 1746.5),
                        new AllocationAgreementRequiredCodeRule("allocation agreement needs a value"))));
    }
}
