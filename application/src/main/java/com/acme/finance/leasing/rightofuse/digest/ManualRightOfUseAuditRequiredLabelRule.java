package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAuditRequiredLabelRule(String message) implements ManualRightOfUseAuditRule {
    @Override
    public List<String> check(ManualRightOfUseAudit item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
