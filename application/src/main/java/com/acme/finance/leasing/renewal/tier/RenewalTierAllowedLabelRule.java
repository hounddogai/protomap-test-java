package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalTierAllowedLabelRule(List<String> allowed) implements RenewalTierRule {
    @Override
    public List<String> check(RenewalTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
