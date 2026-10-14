package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTargetVisibleGuardRule(int limit) implements StatutoryReturnTargetRule {
    @Override
    public List<String> check(StatutoryReturnTarget item) {
        if (item.isVisible() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while visible", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
