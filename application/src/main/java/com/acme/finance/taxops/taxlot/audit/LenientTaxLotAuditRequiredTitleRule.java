package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record LenientTaxLotAuditRequiredTitleRule(String message) implements LenientTaxLotAuditRule {
    @Override
    public List<String> check(LenientTaxLotAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
