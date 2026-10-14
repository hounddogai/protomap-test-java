package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduleManifestRequiredContactEmailRule(String message) implements ScheduleManifestRule {
    @Override
    public List<String> check(ScheduleManifest item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
