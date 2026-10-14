package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionScheduleAllowedNameRule(List<String> allowed) implements ProvisionScheduleRule {
    @Override
    public List<String> check(ProvisionSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
