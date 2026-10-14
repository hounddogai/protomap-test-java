package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentWindowCodeLengthRule(int maxLength) implements GlobalCommitmentWindowRule {
    @Override
    public List<String> check(GlobalCommitmentWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
