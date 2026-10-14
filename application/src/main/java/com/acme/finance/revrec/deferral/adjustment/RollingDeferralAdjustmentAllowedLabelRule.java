package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAdjustmentAllowedLabelRule(List<String> allowed) implements RollingDeferralAdjustmentRule {
    @Override
    public List<String> check(RollingDeferralAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
