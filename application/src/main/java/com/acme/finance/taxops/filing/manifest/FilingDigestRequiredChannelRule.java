package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record FilingDigestRequiredChannelRule(String message) implements FilingDigestRule {
    @Override
    public List<String> check(FilingDigest item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
