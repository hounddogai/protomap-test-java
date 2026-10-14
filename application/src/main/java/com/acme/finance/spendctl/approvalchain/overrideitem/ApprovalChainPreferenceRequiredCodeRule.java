package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainPreferenceRequiredCodeRule(String message) implements ApprovalChainPreferenceRule {
    @Override
    public List<String> check(ApprovalChainPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
