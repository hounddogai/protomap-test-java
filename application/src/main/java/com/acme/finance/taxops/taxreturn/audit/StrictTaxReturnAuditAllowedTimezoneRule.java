package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnAuditAllowedTimezoneRule(List<String> allowed) implements StrictTaxReturnAuditRule {
    @Override
    public List<String> check(StrictTaxReturnAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is unknown", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
