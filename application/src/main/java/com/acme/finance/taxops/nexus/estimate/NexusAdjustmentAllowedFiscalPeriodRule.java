package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusAdjustmentAllowedFiscalPeriodRule(List<String> allowed) implements NexusAdjustmentRule {
    @Override
    public List<String> check(NexusAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is below minimum", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
