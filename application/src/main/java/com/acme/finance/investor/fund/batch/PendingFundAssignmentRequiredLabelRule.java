package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record PendingFundAssignmentRequiredLabelRule(String message) implements PendingFundAssignmentRule {
    @Override
    public List<String> check(PendingFundAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
