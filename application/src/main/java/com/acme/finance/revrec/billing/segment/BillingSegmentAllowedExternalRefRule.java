package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingSegmentAllowedExternalRefRule(List<String> allowed) implements BillingSegmentRule {
    @Override
    public List<String> check(BillingSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is unknown", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
