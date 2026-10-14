package com.acme.finance.spendctl.approvalchain.window;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainWindowStartsAtRangeRule(int min, int max) implements ApprovalChainWindowRule {
    @Override
    public List<String> check(ApprovalChainWindow item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
