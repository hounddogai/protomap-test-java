package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record DefaultApprovalChainProfileCountryLengthRule(int maxLength) implements DefaultApprovalChainProfileRule {
    @Override
    public List<String> check(DefaultApprovalChainProfile item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
