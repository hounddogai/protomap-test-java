package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationDigestAllowedSummaryRule(List<String> allowed) implements LegacyAllocationDigestRule {
    @Override
    public List<String> check(LegacyAllocationDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is above maximum", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
