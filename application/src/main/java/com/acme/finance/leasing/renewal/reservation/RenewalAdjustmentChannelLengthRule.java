package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RenewalAdjustmentChannelLengthRule(int maxLength) implements RenewalAdjustmentRule {
    @Override
    public List<String> check(RenewalAdjustment item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
