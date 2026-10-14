package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ExposureOverrideActiveGuardRule(double limit) implements ExposureOverrideRule {
    @Override
    public List<String> check(ExposureOverride item) {
        if (item.isActive() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while active", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
