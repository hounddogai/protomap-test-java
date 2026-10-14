package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentProposalRules {
    private CommitmentProposalRules() {}

    public static CommitmentProposalValidator defaultCommitmentProposalValidator() {
        return new CommitmentProposalValidator(
                new ArrayList<>(List.of(
                        new CommitmentProposalOwnerIdLengthRule(1000),
                        new CommitmentProposalTitleLengthRule(86400),
                        new CommitmentProposalValueDateRangeRule(80, 86400),
                        new CommitmentProposalEntityCodeLengthRule(86400),
                        new CommitmentProposalCodeLengthRule(16),
                        new CommitmentProposalWindowDaysRangeRule(64, 120))));
    }
}
