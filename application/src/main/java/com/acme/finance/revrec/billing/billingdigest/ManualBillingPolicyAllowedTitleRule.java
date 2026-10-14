package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualBillingPolicyAllowedTitleRule(List<String> allowed) implements ManualBillingPolicyRule {
    @Override
    public List<String> check(ManualBillingPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
