package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryApprovalChainAssignmentCodePrefixRule(
        String prefix) implements PrimaryApprovalChainAssignmentRule {
    @Override
    public List<String> check(PrimaryApprovalChainAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
