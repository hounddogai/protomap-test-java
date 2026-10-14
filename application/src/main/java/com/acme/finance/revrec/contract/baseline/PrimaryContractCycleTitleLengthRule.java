package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractCycleTitleLengthRule(int maxLength) implements PrimaryContractCycleRule {
    @Override
    public List<String> check(PrimaryContractCycle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
