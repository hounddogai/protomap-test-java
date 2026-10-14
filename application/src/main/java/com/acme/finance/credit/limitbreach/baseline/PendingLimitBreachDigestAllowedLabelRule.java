package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachDigestAllowedLabelRule(List<String> allowed) implements PendingLimitBreachDigestRule {
    @Override
    public List<String> check(PendingLimitBreachDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
