package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationAgreementLabelLengthRule(int maxLength) implements RegionalAllocationAgreementRule {
    @Override
    public List<String> check(RegionalAllocationAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
