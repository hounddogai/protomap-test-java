package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDigestAllowedTitleRule(List<String> allowed) implements PrimaryBillingDigestRule {
    @Override
    public List<String> check(PrimaryBillingDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is missing", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
