package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleGroupAllowedExternalRefRule(List<String> allowed) implements ScheduleGroupRule {
    @Override
    public List<String> check(ScheduleGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is below minimum", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
