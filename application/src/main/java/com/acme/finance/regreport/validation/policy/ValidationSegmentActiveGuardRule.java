package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record ValidationSegmentActiveGuardRule(double limit) implements ValidationSegmentRule {
    @Override
    public List<String> check(ValidationSegment item) {
        if (item.isActive() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while active", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
