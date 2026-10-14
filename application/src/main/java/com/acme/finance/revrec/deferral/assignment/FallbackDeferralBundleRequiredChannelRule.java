package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralBundleRequiredChannelRule(String message) implements FallbackDeferralBundleRule {
    @Override
    public List<String> check(FallbackDeferralBundle item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
