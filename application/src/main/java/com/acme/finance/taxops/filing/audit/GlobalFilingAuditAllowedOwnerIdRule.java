package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAuditAllowedOwnerIdRule(List<String> allowed) implements GlobalFilingAuditRule {
    @Override
    public List<String> check(GlobalFilingAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is blocked", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
