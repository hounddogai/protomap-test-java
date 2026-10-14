package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepDraftAllowedTimezoneRule(List<String> allowed) implements SweepDraftRule {
    @Override
    public List<String> check(SweepDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is duplicated", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
