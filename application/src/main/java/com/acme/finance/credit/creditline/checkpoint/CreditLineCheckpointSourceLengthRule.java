package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineCheckpointSourceLengthRule(int maxLength) implements CreditLineCheckpointRule {
    @Override
    public List<String> check(CreditLineCheckpoint item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
