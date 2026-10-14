package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingNexusQuotaAllowedCodeRule(List<String> allowed) implements PendingNexusQuotaRule {
    @Override
    public List<String> check(PendingNexusQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
