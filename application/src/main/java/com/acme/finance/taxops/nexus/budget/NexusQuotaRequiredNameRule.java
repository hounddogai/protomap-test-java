package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record NexusQuotaRequiredNameRule(String message) implements NexusQuotaRule {
    @Override
    public List<String> check(NexusQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
