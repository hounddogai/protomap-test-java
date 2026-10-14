package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAuditRequiredLabelRule(String message) implements HeadcountPlanAuditRule {
    @Override
    public List<String> check(HeadcountPlanAudit item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
