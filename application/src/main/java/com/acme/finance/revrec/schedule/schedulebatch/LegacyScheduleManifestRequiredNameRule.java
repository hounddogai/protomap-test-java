package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleManifestRequiredNameRule(String message) implements LegacyScheduleManifestRule {
    @Override
    public List<String> check(LegacyScheduleManifest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
