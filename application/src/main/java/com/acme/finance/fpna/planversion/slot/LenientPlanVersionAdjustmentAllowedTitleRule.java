package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientPlanVersionAdjustmentAllowedTitleRule(
        List<String> allowed) implements LenientPlanVersionAdjustmentRule {
    @Override
    public List<String> check(LenientPlanVersionAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
