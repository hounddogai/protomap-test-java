package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record ContractAdjustmentLabelLengthRule(int maxLength) implements ContractAdjustmentRule {
    @Override
    public List<String> check(ContractAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
