package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationNoticeRequiredFiscalPeriodRule(String message) implements StrictAllocationNoticeRule {
    @Override
    public List<String> check(StrictAllocationNotice item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
