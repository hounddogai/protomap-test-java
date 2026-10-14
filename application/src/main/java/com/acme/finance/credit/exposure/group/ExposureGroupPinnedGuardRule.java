package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.List;

public record ExposureGroupPinnedGuardRule(double limit) implements ExposureGroupRule {
    @Override
    public List<String> check(ExposureGroup item) {
        if (item.isPinned() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while pinned", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
