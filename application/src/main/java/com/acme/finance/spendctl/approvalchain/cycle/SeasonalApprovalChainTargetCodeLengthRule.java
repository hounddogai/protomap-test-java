package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainTargetCodeLengthRule(int maxLength) implements SeasonalApprovalChainTargetRule {
    @Override
    public List<String> check(SeasonalApprovalChainTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
