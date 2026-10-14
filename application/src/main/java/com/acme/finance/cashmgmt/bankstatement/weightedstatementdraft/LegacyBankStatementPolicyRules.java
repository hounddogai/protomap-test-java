package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public final class LegacyBankStatementPolicyRules {
    private LegacyBankStatementPolicyRules() {}

    public static LegacyBankStatementPolicyValidator defaultLegacyBankStatementPolicyValidator() {
        return new LegacyBankStatementPolicyValidator(
                new ArrayList<>(List.of(
                        new LegacyBankStatementPolicyRequiredSegmentRule("legacy bank statement policy needs a value"),
                        new LegacyBankStatementPolicyWeightRangeRule(4.4, 4220.3),
                        new LegacyBankStatementPolicyAllowedSegmentRule(
                                new ArrayList<>(List.of("capped", "batched", "rolling"))),
                        new LegacyBankStatementPolicyDurationMinutesRangeRule(32, 3600),
                        new LegacyBankStatementPolicyBatchSizeRangeRule(80, 3600),
                        new LegacyBankStatementPolicyLabelLengthRule(3600))));
    }
}
