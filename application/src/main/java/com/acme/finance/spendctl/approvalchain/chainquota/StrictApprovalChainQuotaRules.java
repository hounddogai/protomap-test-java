package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public final class StrictApprovalChainQuotaRules {
    private StrictApprovalChainQuotaRules() {}

    public static StrictApprovalChainQuotaValidator defaultStrictApprovalChainQuotaValidator() {
        return new StrictApprovalChainQuotaValidator(
                new ArrayList<>(List.of(
                        new StrictApprovalChainQuotaOwnerIdLengthRule(80),
                        new StrictApprovalChainQuotaValueDateRangeRule(16, 80),
                        new StrictApprovalChainQuotaRequiredOwnerIdRule("strict approval chain quota needs this field"))));
    }
}
