package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record NexusQuotaEntityCodeLengthRule(int maxLength) implements NexusQuotaRule {
    @Override
    public List<String> check(NexusQuota item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
