package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SchedulePlanAllowedCodeRule(List<String> allowed) implements SchedulePlanRule {
    @Override
    public List<String> check(SchedulePlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
