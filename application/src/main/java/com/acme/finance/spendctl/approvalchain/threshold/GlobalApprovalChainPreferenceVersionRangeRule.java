package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainPreferenceVersionRangeRule(
        int min,
        int max) implements GlobalApprovalChainPreferenceRule {
    @Override
    public List<String> check(GlobalApprovalChainPreference item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
