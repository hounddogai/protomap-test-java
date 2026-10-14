package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolAgreementRequiredExternalRefRule(String message) implements TieredPoolAgreementRule {
    @Override
    public List<String> check(TieredPoolAgreement item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
