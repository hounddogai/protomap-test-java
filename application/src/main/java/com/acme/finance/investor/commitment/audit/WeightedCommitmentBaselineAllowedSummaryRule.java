package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedCommitmentBaselineAllowedSummaryRule(
        List<String> allowed) implements WeightedCommitmentBaselineRule {
    @Override
    public List<String> check(WeightedCommitmentBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is missing", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
