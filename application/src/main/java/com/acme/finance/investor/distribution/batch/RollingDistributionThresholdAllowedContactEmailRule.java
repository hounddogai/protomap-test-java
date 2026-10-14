package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingDistributionThresholdAllowedContactEmailRule(
        List<String> allowed) implements RollingDistributionThresholdRule {
    @Override
    public List<String> check(RollingDistributionThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is expired", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
