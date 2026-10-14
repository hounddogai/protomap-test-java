package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepBaselineAllowedContactEmailRule(List<String> allowed) implements SweepBaselineRule {
    @Override
    public List<String> check(SweepBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is above maximum", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
