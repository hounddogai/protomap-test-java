package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionMappingAllowedChannelRule(List<String> allowed) implements PlanVersionMappingRule {
    @Override
    public List<String> check(PlanVersionMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is too long", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
