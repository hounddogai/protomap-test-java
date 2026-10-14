package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAuditLabelLengthRule(int maxLength) implements ManualRightOfUseAuditRule {
    @Override
    public List<String> check(ManualRightOfUseAudit item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
