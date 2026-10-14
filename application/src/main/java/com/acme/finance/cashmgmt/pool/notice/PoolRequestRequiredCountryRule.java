package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record PoolRequestRequiredCountryRule(String message) implements PoolRequestRule {
    @Override
    public List<String> check(PoolRequest item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
