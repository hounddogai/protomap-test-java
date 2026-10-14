package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseQuotaSummaryLengthRule(int maxLength) implements PrimaryRightOfUseQuotaRule {
    @Override
    public List<String> check(PrimaryRightOfUseQuota item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
