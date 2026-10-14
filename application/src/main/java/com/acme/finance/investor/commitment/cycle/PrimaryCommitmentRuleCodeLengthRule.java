package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentRuleCodeLengthRule(int maxLength) implements PrimaryCommitmentRuleRule {
    @Override
    public List<String> check(PrimaryCommitmentRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
