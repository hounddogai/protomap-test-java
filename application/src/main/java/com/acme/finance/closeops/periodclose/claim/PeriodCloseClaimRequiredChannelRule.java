package com.acme.finance.closeops.periodclose.claim;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseClaimRequiredChannelRule(String message) implements PeriodCloseClaimRule {
    @Override
    public List<String> check(PeriodCloseClaim item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
