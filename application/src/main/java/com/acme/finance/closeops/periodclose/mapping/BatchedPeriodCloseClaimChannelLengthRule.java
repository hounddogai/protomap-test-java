package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseClaimChannelLengthRule(int maxLength) implements BatchedPeriodCloseClaimRule {
    @Override
    public List<String> check(BatchedPeriodCloseClaim item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
