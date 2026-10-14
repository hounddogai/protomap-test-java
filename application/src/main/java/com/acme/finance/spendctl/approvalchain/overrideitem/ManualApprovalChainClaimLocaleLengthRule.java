package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualApprovalChainClaimLocaleLengthRule(int maxLength) implements ManualApprovalChainClaimRule {
    @Override
    public List<String> check(ManualApprovalChainClaim item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
