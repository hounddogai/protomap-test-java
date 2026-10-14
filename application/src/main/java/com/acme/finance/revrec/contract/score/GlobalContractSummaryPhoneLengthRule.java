package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record GlobalContractSummaryPhoneLengthRule(int maxLength) implements GlobalContractSummaryRule {
    @Override
    public List<String> check(GlobalContractSummary item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
