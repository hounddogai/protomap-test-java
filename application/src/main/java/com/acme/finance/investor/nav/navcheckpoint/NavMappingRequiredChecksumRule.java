package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record NavMappingRequiredChecksumRule(String message) implements NavMappingRule {
    @Override
    public List<String> check(NavMapping item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
