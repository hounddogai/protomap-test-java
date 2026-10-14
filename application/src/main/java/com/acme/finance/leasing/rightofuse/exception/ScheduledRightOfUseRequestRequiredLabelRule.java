package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseRequestRequiredLabelRule(String message) implements ScheduledRightOfUseRequestRule {
    @Override
    public List<String> check(ScheduledRightOfUseRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
