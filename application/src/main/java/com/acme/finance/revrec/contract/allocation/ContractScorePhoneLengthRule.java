package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record ContractScorePhoneLengthRule(int maxLength) implements ContractScoreRule {
    @Override
    public List<String> check(ContractScore item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
