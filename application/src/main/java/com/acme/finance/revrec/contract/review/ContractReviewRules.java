package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public final class ContractReviewRules {
    private ContractReviewRules() {}

    public static ContractReviewValidator defaultContractReviewValidator() {
        return new ContractReviewValidator(
                new ArrayList<>(List.of(
                        new ContractReviewTenorDaysRangeRule(32, 64),
                        new ContractReviewUpdatedAtRangeRule(16, 86400),
                        new ContractReviewCodePrefixRule("ACM"))));
    }
}
