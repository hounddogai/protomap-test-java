package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleSnapshotAllowedTitleRule(List<String> allowed) implements LegacyScheduleSnapshotRule {
    @Override
    public List<String> check(LegacyScheduleSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
