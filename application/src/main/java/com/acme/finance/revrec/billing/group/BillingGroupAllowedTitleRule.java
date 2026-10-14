package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingGroupAllowedTitleRule(List<String> allowed) implements BillingGroupRule {
    @Override
    public List<String> check(BillingGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
