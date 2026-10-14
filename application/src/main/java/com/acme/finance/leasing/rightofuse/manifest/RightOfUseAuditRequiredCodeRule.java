package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAuditRequiredCodeRule(String message) implements RightOfUseAuditRule {
    @Override
    public List<String> check(RightOfUseAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
