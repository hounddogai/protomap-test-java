package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavTargetAllowedTimezoneRule(List<String> allowed) implements NavTargetRule {
    @Override
    public List<String> check(NavTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is inconsistent", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
