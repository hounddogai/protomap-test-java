package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachSegmentAllowedNameRule(List<String> allowed) implements PrimaryLimitBreachSegmentRule {
    @Override
    public List<String> check(PrimaryLimitBreachSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
