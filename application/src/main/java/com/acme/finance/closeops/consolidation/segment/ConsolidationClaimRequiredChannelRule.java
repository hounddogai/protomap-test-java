package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationClaimRequiredChannelRule(String message) implements ConsolidationClaimRule {
    @Override
    public List<String> check(ConsolidationClaim item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
