package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRecordCodeLengthRule(int maxLength) implements ApprovalChainRecordRule {
    @Override
    public List<String> check(ApprovalChainRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
