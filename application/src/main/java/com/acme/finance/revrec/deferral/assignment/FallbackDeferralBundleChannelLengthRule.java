package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralBundleChannelLengthRule(int maxLength) implements FallbackDeferralBundleRule {
    @Override
    public List<String> check(FallbackDeferralBundle item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
