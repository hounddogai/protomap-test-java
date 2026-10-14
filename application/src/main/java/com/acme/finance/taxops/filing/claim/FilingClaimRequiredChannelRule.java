package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingClaimRequiredChannelRule(String message) implements FilingClaimRule {
    @Override
    public List<String> check(FilingClaim item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
