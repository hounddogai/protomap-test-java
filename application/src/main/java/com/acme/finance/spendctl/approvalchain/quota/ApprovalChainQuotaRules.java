package com.acme.finance.spendctl.approvalchain.quota;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainQuotaRules {
    private ApprovalChainQuotaRules() {}

    public static ApprovalChainQuotaValidator defaultApprovalChainQuotaValidator() {
        return new ApprovalChainQuotaValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainQuotaRequiredCounterpartyRule("approval chain quota needs this field"),
                        new ApprovalChainQuotaTitleLengthRule(1000),
                        new ApprovalChainQuotaRequiredTitleRule("approval chain quota needs a value"),
                        new ApprovalChainQuotaCodeLengthRule(1000),
                        new ApprovalChainQuotaRatioRangeRule(9.8, 3483.5),
                        new ApprovalChainQuotaAllowedCountryRule(new ArrayList<>(List.of("strict"))))));
    }
}
