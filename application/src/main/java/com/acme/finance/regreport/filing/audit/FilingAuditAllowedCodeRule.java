package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingAuditAllowedCodeRule(List<String> allowed) implements FilingAuditRule {
    @Override
    public List<String> check(FilingAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
