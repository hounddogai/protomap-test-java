package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingDistributionOverrideAllowedNameRule(
        List<String> allowed) implements PendingDistributionOverrideRule {
    @Override
    public List<String> check(PendingDistributionOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
