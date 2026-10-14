package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationProfileLabelLengthRule(int maxLength) implements PrimaryAllocationProfileRule {
    @Override
    public List<String> check(PrimaryAllocationProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
