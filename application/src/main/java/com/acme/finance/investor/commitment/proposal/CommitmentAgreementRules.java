package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentAgreementRules {
    private CommitmentAgreementRules() {}

    public static CommitmentAgreementValidator defaultCommitmentAgreementValidator() {
        return new CommitmentAgreementValidator(
                new ArrayList<>(List.of(
                        new CommitmentAgreementAllowedCategoryRule(new ArrayList<>(List.of("rolling"))),
                        new CommitmentAgreementCostRangeRule(3.1, 4101.9),
                        new CommitmentAgreementCodeLengthRule(3600))));
    }
}
