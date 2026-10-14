package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDigestRequiredCodeRule(String message) implements PrimaryBillingDigestRule {
    @Override
    public List<String> check(PrimaryBillingDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
