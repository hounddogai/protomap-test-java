package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record NavTemplateRequiredCounterpartyRule(String message) implements NavTemplateRule {
    @Override
    public List<String> check(NavTemplate item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
