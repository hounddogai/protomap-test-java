package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public final class CappedApprovalChainRequestRules {
    private CappedApprovalChainRequestRules() {}

    public static CappedApprovalChainRequestValidator defaultCappedApprovalChainRequestValidator() {
        return new CappedApprovalChainRequestValidator(
                new ArrayList<>(List.of(
                        new CappedApprovalChainRequestLabelLengthRule(86400),
                        new CappedApprovalChainRequestCostRangeRule(7.7, 2276.0),
                        new CappedApprovalChainRequestBookingDateRangeRule(32, 86400),
                        new CappedApprovalChainRequestFiscalPeriodLengthRule(3600),
                        new CappedApprovalChainRequestRequiredCodeRule("capped approval chain request needs a value"))));
    }
}
