package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record HeadcountPlanRecordCodePrefixRule(String prefix) implements HeadcountPlanRecordRule {
    @Override
    public List<String> check(HeadcountPlanRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
