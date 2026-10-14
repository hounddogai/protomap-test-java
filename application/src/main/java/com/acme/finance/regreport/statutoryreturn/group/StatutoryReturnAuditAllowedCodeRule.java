package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAuditAllowedCodeRule(List<String> allowed) implements StatutoryReturnAuditRule {
    @Override
    public List<String> check(StatutoryReturnAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
