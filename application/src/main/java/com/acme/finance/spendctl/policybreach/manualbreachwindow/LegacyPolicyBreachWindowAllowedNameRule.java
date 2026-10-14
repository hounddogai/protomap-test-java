package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachWindowAllowedNameRule(List<String> allowed) implements LegacyPolicyBreachWindowRule {
    @Override
    public List<String> check(LegacyPolicyBreachWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
