package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavTierAllowedEntityCodeRule(List<String> allowed) implements NavTierRule {
    @Override
    public List<String> check(NavTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is unknown", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
