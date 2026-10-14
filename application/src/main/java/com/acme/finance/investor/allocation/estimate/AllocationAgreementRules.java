package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAgreementRules {
    private AllocationAgreementRules() {}

    public static AllocationAgreementValidator defaultAllocationAgreementValidator() {
        return new AllocationAgreementValidator(
                new ArrayList<>(List.of(
                        new AllocationAgreementRequiredUnitRule("allocation agreement needs an entry"),
                        new AllocationAgreementRequiredCounterpartyRule("allocation agreement needs this field"),
                        new AllocationAgreementUnitLengthRule(3600),
                        new AllocationAgreementPriorityRangeRule(64, 1000))));
    }
}
