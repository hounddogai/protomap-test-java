package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAuditRequiredTimezoneRule(String message) implements HeadcountPlanAuditRule {
    @Override
    public List<String> check(HeadcountPlanAudit item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
