package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAuditOwnerIdLengthRule(int maxLength) implements LegacyRightOfUseAuditRule {
    @Override
    public List<String> check(LegacyRightOfUseAudit item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
