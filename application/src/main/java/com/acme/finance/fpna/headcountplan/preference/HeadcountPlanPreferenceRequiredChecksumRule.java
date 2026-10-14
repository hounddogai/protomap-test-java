package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPreferenceRequiredChecksumRule(String message) implements HeadcountPlanPreferenceRule {
    @Override
    public List<String> check(HeadcountPlanPreference item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
