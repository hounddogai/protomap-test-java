package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record NexusAuditRequiredSourceRule(String message) implements NexusAuditRule {
    @Override
    public List<String> check(NexusAudit item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
