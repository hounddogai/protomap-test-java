package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public record ContractSegmentLabelLengthRule(int maxLength) implements ContractSegmentRule {
    @Override
    public List<String> check(ContractSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
