package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainProfileCodeLengthRule(int maxLength) implements GlobalApprovalChainProfileRule {
    @Override
    public List<String> check(GlobalApprovalChainProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
