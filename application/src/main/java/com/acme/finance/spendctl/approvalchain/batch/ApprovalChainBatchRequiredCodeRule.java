package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBatchRequiredCodeRule(String message) implements ApprovalChainBatchRule {
    @Override
    public List<String> check(ApprovalChainBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
