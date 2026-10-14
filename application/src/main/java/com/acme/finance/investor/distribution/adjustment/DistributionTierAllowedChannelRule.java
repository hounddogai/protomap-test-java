package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionTierAllowedChannelRule(List<String> allowed) implements DistributionTierRule {
    @Override
    public List<String> check(DistributionTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is duplicated", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
