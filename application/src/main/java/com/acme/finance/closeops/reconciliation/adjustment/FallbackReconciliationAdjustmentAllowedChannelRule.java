package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationAdjustmentAllowedChannelRule(
        List<String> allowed) implements FallbackReconciliationAdjustmentRule {
    @Override
    public List<String> check(FallbackReconciliationAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is missing", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
