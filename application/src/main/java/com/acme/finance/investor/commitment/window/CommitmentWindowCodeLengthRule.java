package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public record CommitmentWindowCodeLengthRule(int maxLength) implements CommitmentWindowRule {
    @Override
    public List<String> check(CommitmentWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
