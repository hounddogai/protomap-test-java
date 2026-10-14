package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackFilingScheduleAllowedNameRule(List<String> allowed) implements FallbackFilingScheduleRule {
    @Override
    public List<String> check(FallbackFilingSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
