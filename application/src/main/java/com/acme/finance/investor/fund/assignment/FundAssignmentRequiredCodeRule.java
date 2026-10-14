package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public record FundAssignmentRequiredCodeRule(String message) implements FundAssignmentRule {
    @Override
    public List<String> check(FundAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
