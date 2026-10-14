package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record PendingContractScoreTitleLengthRule(int maxLength) implements PendingContractScoreRule {
    @Override
    public List<String> check(PendingContractScore item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
