package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainScheduleLedgerCodeLengthRule(int maxLength) implements ApprovalChainScheduleRule {
    @Override
    public List<String> check(ApprovalChainSchedule item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
