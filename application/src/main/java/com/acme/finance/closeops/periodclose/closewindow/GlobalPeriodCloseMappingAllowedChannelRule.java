package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalPeriodCloseMappingAllowedChannelRule(List<String> allowed) implements GlobalPeriodCloseMappingRule {
    @Override
    public List<String> check(GlobalPeriodCloseMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is duplicated", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
