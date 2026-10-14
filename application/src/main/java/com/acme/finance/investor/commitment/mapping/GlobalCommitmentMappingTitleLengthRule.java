package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentMappingTitleLengthRule(int maxLength) implements GlobalCommitmentMappingRule {
    @Override
    public List<String> check(GlobalCommitmentMapping item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
