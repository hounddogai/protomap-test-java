package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedCovenantTierAllowedOwnerIdRule(List<String> allowed) implements WeightedCovenantTierRule {
    @Override
    public List<String> check(WeightedCovenantTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is above maximum", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
