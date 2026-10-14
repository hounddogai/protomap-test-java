package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineAuditRules {
    private CreditLineAuditRules() {}

    public static CreditLineAuditValidator defaultCreditLineAuditValidator() {
        return new CreditLineAuditValidator(
                new ArrayList<>(List.of(
                        new CreditLineAuditCeilingRangeRule(0.3, 2528.6),
                        new CreditLineAuditCodeLengthRule(64),
                        new CreditLineAuditAllowedCodeRule(new ArrayList<>(List.of("rolling", "capped"))),
                        new CreditLineAuditAmountRangeRule(8.8, 4247.0),
                        new CreditLineAuditCodePrefixRule("X"))));
    }
}
