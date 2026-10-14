package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SchedulePolicyAllowedNameRule(List<String> allowed) implements SchedulePolicyRule {
    @Override
    public List<String> check(SchedulePolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
