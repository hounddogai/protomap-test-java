package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainRequestBookingDateRangeRule(
        int min,
        int max) implements CappedApprovalChainRequestRule {
    @Override
    public List<String> check(CappedApprovalChainRequest item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
