package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public record NavDigestRequiredCostCenterRule(String message) implements NavDigestRule {
    @Override
    public List<String> check(NavDigest item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
