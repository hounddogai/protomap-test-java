package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposurePlanAllowedChannelRule(List<String> allowed) implements ExposurePlanRule {
    @Override
    public List<String> check(ExposurePlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is stale", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
