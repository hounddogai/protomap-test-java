package com.acme.finance.revrec.billing.digest;

import java.util.ArrayList;
import java.util.List;

public record BillingDigestRequiredCodeRule(String message) implements BillingDigestRule {
    @Override
    public List<String> check(BillingDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
