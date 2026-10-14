package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public record ContractTargetLabelLengthRule(int maxLength) implements ContractTargetRule {
    @Override
    public List<String> check(ContractTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
