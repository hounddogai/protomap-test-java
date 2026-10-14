package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentWindowTitleLengthRule(int maxLength) implements GlobalCommitmentWindowRule {
    @Override
    public List<String> check(GlobalCommitmentWindow item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
