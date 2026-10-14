package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentNoticeRules {
    private CommitmentNoticeRules() {}

    public static CommitmentNoticeValidator defaultCommitmentNoticeValidator() {
        return new CommitmentNoticeValidator(
                new ArrayList<>(List.of(
                        new CommitmentNoticeDurationMinutesRangeRule(64, 80),
                        new CommitmentNoticeCodePrefixRule("OPS"),
                        new CommitmentNoticeAllowedCategoryRule(new ArrayList<>(List.of("weighted", "capped", "pending"))))));
    }
}
