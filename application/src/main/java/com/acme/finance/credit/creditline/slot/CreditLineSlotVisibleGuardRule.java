package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record CreditLineSlotVisibleGuardRule(double limit) implements CreditLineSlotRule {
    @Override
    public List<String> check(CreditLineSlot item) {
        if (item.isVisible() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while visible", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
