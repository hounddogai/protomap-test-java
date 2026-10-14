package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record SeasonalRightOfUseAuditCodeLengthRule(int maxLength) implements SeasonalRightOfUseAuditRule {
    @Override
    public List<String> check(SeasonalRightOfUseAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
