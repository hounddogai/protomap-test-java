package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTierAllowedNameRule(List<String> allowed) implements HeadcountPlanTierRule {
    @Override
    public List<String> check(HeadcountPlanTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
