package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitWindowAllowedLabelRule(List<String> allowed) implements WeightedSpendLimitWindowRule {
    @Override
    public List<String> check(WeightedSpendLimitWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is out of range", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
