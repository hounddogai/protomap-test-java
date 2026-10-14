package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseClaimRequiredChannelRule(String message) implements BatchedPeriodCloseClaimRule {
    @Override
    public List<String> check(BatchedPeriodCloseClaim item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
