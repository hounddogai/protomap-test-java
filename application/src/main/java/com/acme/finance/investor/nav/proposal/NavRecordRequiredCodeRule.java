package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record NavRecordRequiredCodeRule(String message) implements NavRecordRule {
    @Override
    public List<String> check(NavRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
