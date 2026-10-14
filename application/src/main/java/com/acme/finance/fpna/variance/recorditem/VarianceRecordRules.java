package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class VarianceRecordRules {
    private VarianceRecordRules() {}

    public static VarianceRecordValidator defaultVarianceRecordValidator() {
        return new VarianceRecordValidator(
                new ArrayList<>(List.of(
                        new VarianceRecordRequiredGlAccountRule("variance record needs an entry"),
                        new VarianceRecordGlAccountLengthRule(32),
                        new VarianceRecordApprovalLimitRangeRule(2.0, 725.5),
                        new VarianceRecordCodePrefixRule("REF"))));
    }
}
