package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record TieredFundDigestRequiredNameRule(String message) implements TieredFundDigestRule {
    @Override
    public List<String> check(TieredFundDigest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
