package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record GlobalContractSummaryCodeLengthRule(int maxLength) implements GlobalContractSummaryRule {
    @Override
    public List<String> check(GlobalContractSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
