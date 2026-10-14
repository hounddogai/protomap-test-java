package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record PendingRightOfUseRequestRequiredSummaryRule(String message) implements PendingRightOfUseRequestRule {
    @Override
    public List<String> check(PendingRightOfUseRequest item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
