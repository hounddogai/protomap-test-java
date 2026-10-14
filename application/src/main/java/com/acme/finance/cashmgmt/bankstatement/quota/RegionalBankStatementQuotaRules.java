package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBankStatementQuotaRules {
    private RegionalBankStatementQuotaRules() {}

    public static RegionalBankStatementQuotaValidator defaultRegionalBankStatementQuotaValidator() {
        return new RegionalBankStatementQuotaValidator(
                new ArrayList<>(List.of(
                        new RegionalBankStatementQuotaRequiredChannelRule("regional bank statement quota needs this field"),
                        new RegionalBankStatementQuotaCapacityRangeRule(86400, 86400),
                        new RegionalBankStatementQuotaAmountRangeRule(0.7, 57.2),
                        new RegionalBankStatementQuotaChannelLengthRule(64),
                        new RegionalBankStatementQuotaAllowedCodeRule(new ArrayList<>(List.of("manual", "capped", "regional"))))));
    }
}
