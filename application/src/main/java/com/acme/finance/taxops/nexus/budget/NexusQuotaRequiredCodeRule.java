package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record NexusQuotaRequiredCodeRule(String message) implements NexusQuotaRule {
    @Override
    public List<String> check(NexusQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
