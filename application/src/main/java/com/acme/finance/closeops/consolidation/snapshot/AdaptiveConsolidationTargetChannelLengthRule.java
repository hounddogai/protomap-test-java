package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveConsolidationTargetChannelLengthRule(int maxLength) implements AdaptiveConsolidationTargetRule {
    @Override
    public List<String> check(AdaptiveConsolidationTarget item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
