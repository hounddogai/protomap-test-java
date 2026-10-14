package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainVarianceRequiredLedgerCodeRule(String message) implements ApprovalChainVarianceRule {
    @Override
    public List<String> check(ApprovalChainVariance item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
