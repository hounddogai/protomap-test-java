package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleSlotAllowedExternalRefRule(List<String> allowed) implements ScheduleSlotRule {
    @Override
    public List<String> check(ScheduleSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is duplicated", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
