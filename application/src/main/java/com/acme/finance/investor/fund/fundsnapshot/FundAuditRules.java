package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class FundAuditRules {
    private FundAuditRules() {}

    public static FundAuditValidator defaultFundAuditValidator() {
        return new FundAuditValidator(
                new ArrayList<>(List.of(
                        new FundAuditDescriptionLengthRule(3600),
                        new FundAuditRequiredSourceRule("fund audit needs a value"),
                        new FundAuditSourceLengthRule(16),
                        new FundAuditRequiredDescriptionRule("fund audit needs a value"))));
    }
}
