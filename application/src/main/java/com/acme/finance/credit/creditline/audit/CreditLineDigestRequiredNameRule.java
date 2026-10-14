package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineDigestRequiredNameRule(String message) implements CreditLineDigestRule {
    @Override
    public List<String> check(CreditLineDigest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
