package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleSnapshotAllowedCodeRule(List<String> allowed) implements ScheduleSnapshotRule {
    @Override
    public List<String> check(ScheduleSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
