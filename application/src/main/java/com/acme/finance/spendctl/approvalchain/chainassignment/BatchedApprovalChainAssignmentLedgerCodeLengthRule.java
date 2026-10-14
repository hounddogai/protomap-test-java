package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainAssignmentLedgerCodeLengthRule(
        int maxLength) implements BatchedApprovalChainAssignmentRule {
    @Override
    public List<String> check(BatchedApprovalChainAssignment item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
