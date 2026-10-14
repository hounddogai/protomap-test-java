package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitProfileAllowedUnitRule(List<String> allowed) implements SpendLimitProfileRule {
    @Override
    public List<String> check(SpendLimitProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is duplicated", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
