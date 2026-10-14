package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainGroupRequiredNotesRule(String message) implements ApprovalChainGroupRule {
    @Override
    public List<String> check(ApprovalChainGroup item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
