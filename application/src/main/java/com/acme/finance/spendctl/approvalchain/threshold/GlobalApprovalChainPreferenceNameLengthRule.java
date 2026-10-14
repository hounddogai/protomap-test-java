package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainPreferenceNameLengthRule(int maxLength) implements GlobalApprovalChainPreferenceRule {
    @Override
    public List<String> check(GlobalApprovalChainPreference item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
