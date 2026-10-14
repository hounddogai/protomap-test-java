package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleManifestAllowedNameRule(List<String> allowed) implements LegacyScheduleManifestRule {
    @Override
    public List<String> check(LegacyScheduleManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
