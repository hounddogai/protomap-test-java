package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedNavGroupAllowedNameRule(List<String> allowed) implements CappedNavGroupRule {
    @Override
    public List<String> check(CappedNavGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
