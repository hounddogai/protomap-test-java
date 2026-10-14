package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CappedCommitmentMappingCodeLengthRule(int maxLength) implements CappedCommitmentMappingRule {
    @Override
    public List<String> check(CappedCommitmentMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
