package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedContractAssignmentRules {
    private WeightedContractAssignmentRules() {}

    public static WeightedContractAssignmentValidator defaultWeightedContractAssignmentValidator() {
        return new WeightedContractAssignmentValidator(
                new ArrayList<>(List.of(
                        new WeightedContractAssignmentRequiredLocaleRule("weighted contract assignment needs an entry"),
                        new WeightedContractAssignmentLabelLengthRule(255),
                        new WeightedContractAssignmentApprovalLimitRangeRule(6.8, 1384.3),
                        new WeightedContractAssignmentRequiredLabelRule("weighted contract assignment needs an entry"),
                        new WeightedContractAssignmentLocaleLengthRule(120))));
    }
}
