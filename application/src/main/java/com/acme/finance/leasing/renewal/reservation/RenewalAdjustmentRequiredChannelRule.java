package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RenewalAdjustmentRequiredChannelRule(String message) implements RenewalAdjustmentRule {
    @Override
    public List<String> check(RenewalAdjustment item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
