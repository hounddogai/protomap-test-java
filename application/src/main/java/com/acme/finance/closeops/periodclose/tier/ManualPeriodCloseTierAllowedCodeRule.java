package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseTierAllowedCodeRule(List<String> allowed) implements ManualPeriodCloseTierRule {
    @Override
    public List<String> check(ManualPeriodCloseTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
