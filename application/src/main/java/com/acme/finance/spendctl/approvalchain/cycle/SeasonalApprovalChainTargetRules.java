package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalApprovalChainTargetRules {
    private SeasonalApprovalChainTargetRules() {}

    public static SeasonalApprovalChainTargetValidator defaultSeasonalApprovalChainTargetValidator() {
        return new SeasonalApprovalChainTargetValidator(
                new ArrayList<>(List.of(
                        new SeasonalApprovalChainTargetRequiredNameRule("seasonal approval chain target needs this field"),
                        new SeasonalApprovalChainTargetCodeLengthRule(32),
                        new SeasonalApprovalChainTargetPhoneLengthRule(86400),
                        new SeasonalApprovalChainTargetApprovalLimitRangeRule(4.0, 1357.3),
                        new SeasonalApprovalChainTargetRequiredPhoneRule("seasonal approval chain target needs an entry"),
                        new SeasonalApprovalChainTargetInvoiceRefLengthRule(80))));
    }
}
