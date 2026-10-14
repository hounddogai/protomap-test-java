package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainNoticeRequiredNotesRule(String message) implements ApprovalChainNoticeRule {
    @Override
    public List<String> check(ApprovalChainNotice item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
