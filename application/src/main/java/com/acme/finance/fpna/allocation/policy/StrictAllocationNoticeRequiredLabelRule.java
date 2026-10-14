package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationNoticeRequiredLabelRule(String message) implements StrictAllocationNoticeRule {
    @Override
    public List<String> check(StrictAllocationNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
