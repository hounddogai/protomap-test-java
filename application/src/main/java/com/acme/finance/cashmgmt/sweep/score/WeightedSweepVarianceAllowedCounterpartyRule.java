package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedSweepVarianceAllowedCounterpartyRule(List<String> allowed) implements WeightedSweepVarianceRule {
    @Override
    public List<String> check(WeightedSweepVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is stale", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
