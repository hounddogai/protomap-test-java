package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitThresholdAllowedLabelRule(List<String> allowed) implements SpendLimitThresholdRule {
    @Override
    public List<String> check(SpendLimitThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
