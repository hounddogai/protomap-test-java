package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainScheduleRequiredLedgerCodeRule(String message) implements ApprovalChainScheduleRule {
    @Override
    public List<String> check(ApprovalChainSchedule item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
