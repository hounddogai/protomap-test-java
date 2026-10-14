package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackTaxReturnAuditAllowedTitleRule(List<String> allowed) implements FallbackTaxReturnAuditRule {
    @Override
    public List<String> check(FallbackTaxReturnAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
