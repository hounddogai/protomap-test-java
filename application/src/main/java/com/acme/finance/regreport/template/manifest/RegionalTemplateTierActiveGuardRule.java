package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateTierActiveGuardRule(double limit) implements RegionalTemplateTierRule {
    @Override
    public List<String> check(RegionalTemplateTier item) {
        if (item.isActive() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while active", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
