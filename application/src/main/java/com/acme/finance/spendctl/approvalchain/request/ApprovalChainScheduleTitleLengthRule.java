package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainScheduleTitleLengthRule(int maxLength) implements ApprovalChainScheduleRule {
    @Override
    public List<String> check(ApprovalChainSchedule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
