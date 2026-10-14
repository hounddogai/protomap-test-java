package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public record TieredNavOverrideRequiredExternalRefRule(String message) implements TieredNavOverrideRule {
    @Override
    public List<String> check(TieredNavOverride item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
