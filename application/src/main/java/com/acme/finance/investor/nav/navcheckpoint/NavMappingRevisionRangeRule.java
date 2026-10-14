package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record NavMappingRevisionRangeRule(int min, int max) implements NavMappingRule {
    @Override
    public List<String> check(NavMapping item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
