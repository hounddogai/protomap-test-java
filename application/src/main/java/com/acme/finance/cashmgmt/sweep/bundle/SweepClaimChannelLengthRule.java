package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;

public record SweepClaimChannelLengthRule(int maxLength) implements SweepClaimRule {
    @Override
    public List<String> check(SweepClaim item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
