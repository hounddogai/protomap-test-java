package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record SeasonalRightOfUseAuditLabelLengthRule(int maxLength) implements SeasonalRightOfUseAuditRule {
    @Override
    public List<String> check(SeasonalRightOfUseAudit item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
