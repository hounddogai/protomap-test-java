package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleManifestNameLengthRule(int maxLength) implements LegacyScheduleManifestRule {
    @Override
    public List<String> check(LegacyScheduleManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
