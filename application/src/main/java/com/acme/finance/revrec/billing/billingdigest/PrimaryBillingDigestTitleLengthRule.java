package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDigestTitleLengthRule(int maxLength) implements PrimaryBillingDigestRule {
    @Override
    public List<String> check(PrimaryBillingDigest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
