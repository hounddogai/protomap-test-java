package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotAuditRules {
    private TaxLotAuditRules() {}

    public static TaxLotAuditValidator defaultTaxLotAuditValidator() {
        return new TaxLotAuditValidator(
                new ArrayList<>(List.of(
                        new TaxLotAuditCodeLengthRule(1000),
                        new TaxLotAuditCreatedAtRangeRule(86400, 86400),
                        new TaxLotAuditAllowedCodeRule(new ArrayList<>(List.of("strict", "primary"))))));
    }
}
