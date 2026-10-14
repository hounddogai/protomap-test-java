package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainNoticeRequiredNameRule(String message) implements ApprovalChainNoticeRule {
    @Override
    public List<String> check(ApprovalChainNotice item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
