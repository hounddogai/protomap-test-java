package com.acme.finance.spendctl.approvalchain.window;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainWindowExternalRefLengthRule(int maxLength) implements ApprovalChainWindowRule {
    @Override
    public List<String> check(ApprovalChainWindow item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
