package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RollingHeadcountPlanOverrideRequiredInvoiceRefRule(
        String message) implements RollingHeadcountPlanOverrideRule {
    @Override
    public List<String> check(RollingHeadcountPlanOverride item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
