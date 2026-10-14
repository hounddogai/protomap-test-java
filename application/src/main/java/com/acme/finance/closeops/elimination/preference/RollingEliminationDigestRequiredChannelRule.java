package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record RollingEliminationDigestRequiredChannelRule(String message) implements RollingEliminationDigestRule {
    @Override
    public List<String> check(RollingEliminationDigest item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
