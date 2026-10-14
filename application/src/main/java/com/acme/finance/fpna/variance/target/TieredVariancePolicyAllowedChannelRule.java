package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredVariancePolicyAllowedChannelRule(List<String> allowed) implements TieredVariancePolicyRule {
    @Override
    public List<String> check(TieredVariancePolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is not allowed", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
