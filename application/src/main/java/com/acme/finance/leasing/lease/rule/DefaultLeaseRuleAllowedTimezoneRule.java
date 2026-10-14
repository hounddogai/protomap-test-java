package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseRuleAllowedTimezoneRule(List<String> allowed) implements DefaultLeaseRuleRule {
    @Override
    public List<String> check(DefaultLeaseRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is stale", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
