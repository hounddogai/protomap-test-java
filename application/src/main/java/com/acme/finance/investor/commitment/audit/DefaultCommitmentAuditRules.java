package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCommitmentAuditRules {
    private DefaultCommitmentAuditRules() {}

    public static DefaultCommitmentAuditValidator defaultDefaultCommitmentAuditValidator() {
        return new DefaultCommitmentAuditValidator(
                new ArrayList<>(List.of(
                        new DefaultCommitmentAuditCodeLengthRule(64),
                        new DefaultCommitmentAuditCurrencyLengthRule(80),
                        new DefaultCommitmentAuditCodePrefixRule("X"),
                        new DefaultCommitmentAuditRequiredCurrencyRule("default commitment audit needs an entry"),
                        new DefaultCommitmentAuditNameLengthRule(80),
                        new DefaultCommitmentAuditChannelLengthRule(64))));
    }
}
