package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryCovenantAuditAllowedDescriptionRule(List<String> allowed) implements PrimaryCovenantAuditRule {
    @Override
    public List<String> check(PrimaryCovenantAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is above maximum", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
