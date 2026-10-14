package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleBundleAllowedExternalRefRule(List<String> allowed) implements ScheduleBundleRule {
    @Override
    public List<String> check(ScheduleBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is not allowed", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
