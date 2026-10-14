package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledDeferralAdjustmentAllowedLabelRule(
        List<String> allowed) implements ScheduledDeferralAdjustmentRule {
    @Override
    public List<String> check(ScheduledDeferralAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
