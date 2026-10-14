package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainExceptionRequiredCodeRule(String message) implements ApprovalChainExceptionRule {
    @Override
    public List<String> check(ApprovalChainException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
