package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseQuotaRequiredSummaryRule(String message) implements RightOfUseQuotaRule {
    @Override
    public List<String> check(RightOfUseQuota item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
