package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveApprovalChainThresholdTimezoneLengthRule(
        int maxLength) implements AdaptiveApprovalChainThresholdRule {
    @Override
    public List<String> check(AdaptiveApprovalChainThreshold item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
