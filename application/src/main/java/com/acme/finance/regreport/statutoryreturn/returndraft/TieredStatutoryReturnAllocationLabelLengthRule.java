package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnAllocationLabelLengthRule(
        int maxLength) implements TieredStatutoryReturnAllocationRule {
    @Override
    public List<String> check(TieredStatutoryReturnAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
