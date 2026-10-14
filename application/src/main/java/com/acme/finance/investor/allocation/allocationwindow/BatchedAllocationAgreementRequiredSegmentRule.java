package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationAgreementRequiredSegmentRule(String message) implements BatchedAllocationAgreementRule {
    @Override
    public List<String> check(BatchedAllocationAgreement item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
