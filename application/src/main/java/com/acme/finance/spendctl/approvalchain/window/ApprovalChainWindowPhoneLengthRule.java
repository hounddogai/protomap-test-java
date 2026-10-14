package com.acme.finance.spendctl.approvalchain.window;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainWindowPhoneLengthRule(int maxLength) implements ApprovalChainWindowRule {
    @Override
    public List<String> check(ApprovalChainWindow item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
