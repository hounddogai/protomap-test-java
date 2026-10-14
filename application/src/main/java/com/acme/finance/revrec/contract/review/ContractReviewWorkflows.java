package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractReviewWorkflows {
    private ContractReviewWorkflows() {}

    public static ContractReviewCoordinator newContractReviewCoordinator(ContractReviewStore store, Clock clock) {
        return new ContractReviewCoordinator(
                store,
                ContractReviewRules.defaultContractReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
