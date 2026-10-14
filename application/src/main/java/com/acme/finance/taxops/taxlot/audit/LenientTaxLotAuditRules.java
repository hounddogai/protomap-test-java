package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public final class LenientTaxLotAuditRules {
    private LenientTaxLotAuditRules() {}

    public static LenientTaxLotAuditValidator defaultLenientTaxLotAuditValidator() {
        return new LenientTaxLotAuditValidator(
                new ArrayList<>(List.of(
                        new LenientTaxLotAuditAllowedRegionRule(new ArrayList<>()),
                        new LenientTaxLotAuditRequiredCodeRule("lenient tax lot audit needs a value"),
                        new LenientTaxLotAuditRequiredTitleRule("lenient tax lot audit needs an entry"),
                        new LenientTaxLotAuditRequiredEntityCodeRule("lenient tax lot audit needs an entry"),
                        new LenientTaxLotAuditCodePrefixRule("OPS"))));
    }
}
