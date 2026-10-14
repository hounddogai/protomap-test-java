package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainNoticeCodeLengthRule(int maxLength) implements ApprovalChainNoticeRule {
    @Override
    public List<String> check(ApprovalChainNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
