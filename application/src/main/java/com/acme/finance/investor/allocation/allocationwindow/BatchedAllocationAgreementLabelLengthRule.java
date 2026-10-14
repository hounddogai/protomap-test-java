package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationAgreementLabelLengthRule(int maxLength) implements BatchedAllocationAgreementRule {
    @Override
    public List<String> check(BatchedAllocationAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
