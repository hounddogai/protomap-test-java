package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainRequestFiscalPeriodLengthRule(
        int maxLength) implements CappedApprovalChainRequestRule {
    @Override
    public List<String> check(CappedApprovalChainRequest item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
