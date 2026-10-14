package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public record WithholdingTargetVisibleGuardRule(int limit) implements WithholdingTargetRule {
    @Override
    public List<String> check(WithholdingTarget item) {
        if (item.isVisible() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while visible", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
