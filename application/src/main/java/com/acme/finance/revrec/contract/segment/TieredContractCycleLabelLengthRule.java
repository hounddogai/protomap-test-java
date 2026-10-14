package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record TieredContractCycleLabelLengthRule(int maxLength) implements TieredContractCycleRule {
    @Override
    public List<String> check(TieredContractCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
