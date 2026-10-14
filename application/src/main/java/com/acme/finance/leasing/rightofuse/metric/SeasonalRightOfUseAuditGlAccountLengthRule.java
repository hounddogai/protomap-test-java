package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record SeasonalRightOfUseAuditGlAccountLengthRule(int maxLength) implements SeasonalRightOfUseAuditRule {
    @Override
    public List<String> check(SeasonalRightOfUseAudit item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
