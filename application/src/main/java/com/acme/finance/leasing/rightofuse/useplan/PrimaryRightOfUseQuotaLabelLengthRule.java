package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseQuotaLabelLengthRule(int maxLength) implements PrimaryRightOfUseQuotaRule {
    @Override
    public List<String> check(PrimaryRightOfUseQuota item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
