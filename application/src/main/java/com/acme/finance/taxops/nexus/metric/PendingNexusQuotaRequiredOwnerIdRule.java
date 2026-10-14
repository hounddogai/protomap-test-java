package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusQuotaRequiredOwnerIdRule(String message) implements PendingNexusQuotaRule {
    @Override
    public List<String> check(PendingNexusQuota item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
