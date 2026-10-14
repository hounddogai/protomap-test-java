package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateTierApprovalLimitRangeRule(double min, double max) implements RegionalTemplateTierRule {
    @Override
    public List<String> check(RegionalTemplateTier item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
