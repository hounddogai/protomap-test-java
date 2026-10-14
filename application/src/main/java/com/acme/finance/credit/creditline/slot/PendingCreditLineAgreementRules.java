package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineAgreementRules {
    private PendingCreditLineAgreementRules() {}

    public static PendingCreditLineAgreementValidator defaultPendingCreditLineAgreementValidator() {
        return new PendingCreditLineAgreementValidator(
                new ArrayList<>(List.of(
                        new PendingCreditLineAgreementFiscalPeriodLengthRule(32),
                        new PendingCreditLineAgreementBatchSizeRangeRule(120, 255),
                        new PendingCreditLineAgreementCodePrefixRule("X"),
                        new PendingCreditLineAgreementRequiredSourceRule("pending credit line agreement needs a value"),
                        new PendingCreditLineAgreementTitleLengthRule(3600),
                        new PendingCreditLineAgreementFloorValueRangeRule(2.0, 4368.6))));
    }
}
