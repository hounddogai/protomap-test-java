package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAuditCodeLengthRule(int maxLength) implements TaxLotAuditRule {
    @Override
    public List<String> check(TaxLotAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
