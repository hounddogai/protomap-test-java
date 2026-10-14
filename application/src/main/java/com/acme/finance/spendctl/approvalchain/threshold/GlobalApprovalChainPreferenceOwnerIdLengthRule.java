package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainPreferenceOwnerIdLengthRule(
        int maxLength) implements GlobalApprovalChainPreferenceRule {
    @Override
    public List<String> check(GlobalApprovalChainPreference item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
