package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusQuotaOwnerIdLengthRule(int maxLength) implements PendingNexusQuotaRule {
    @Override
    public List<String> check(PendingNexusQuota item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
