package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentThresholdAllowedTitleRule(
        List<String> allowed) implements DefaultCommitmentThresholdRule {
    @Override
    public List<String> check(DefaultCommitmentThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
