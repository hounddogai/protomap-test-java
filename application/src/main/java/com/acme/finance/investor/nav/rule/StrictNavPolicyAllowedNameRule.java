package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictNavPolicyAllowedNameRule(List<String> allowed) implements StrictNavPolicyRule {
    @Override
    public List<String> check(StrictNavPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
