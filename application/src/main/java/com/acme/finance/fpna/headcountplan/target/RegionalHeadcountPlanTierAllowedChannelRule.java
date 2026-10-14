package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanTierAllowedChannelRule(
        List<String> allowed) implements RegionalHeadcountPlanTierRule {
    @Override
    public List<String> check(RegionalHeadcountPlanTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is below minimum", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
