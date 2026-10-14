package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualCovenantTierAllowedNameRule(List<String> allowed) implements ManualCovenantTierRule {
    @Override
    public List<String> check(ManualCovenantTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
