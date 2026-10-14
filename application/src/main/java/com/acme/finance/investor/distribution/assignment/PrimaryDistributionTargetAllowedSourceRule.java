package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionTargetAllowedSourceRule(
        List<String> allowed) implements PrimaryDistributionTargetRule {
    @Override
    public List<String> check(PrimaryDistributionTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is unknown", item.getSource())));
        }
        return new ArrayList<>();
    }
}
