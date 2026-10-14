package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record DefaultApprovalChainProfileLabelLengthRule(int maxLength) implements DefaultApprovalChainProfileRule {
    @Override
    public List<String> check(DefaultApprovalChainProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
