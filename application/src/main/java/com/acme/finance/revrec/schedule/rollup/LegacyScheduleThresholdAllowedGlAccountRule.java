package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleThresholdAllowedGlAccountRule(List<String> allowed) implements LegacyScheduleThresholdRule {
    @Override
    public List<String> check(LegacyScheduleThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is blocked", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
