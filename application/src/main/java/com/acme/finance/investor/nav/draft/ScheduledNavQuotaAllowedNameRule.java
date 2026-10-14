package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledNavQuotaAllowedNameRule(List<String> allowed) implements ScheduledNavQuotaRule {
    @Override
    public List<String> check(ScheduledNavQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
