package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledBankStatementAgreementEngines {
    private ScheduledBankStatementAgreementEngines() {}

    public static ScheduledBankStatementAgreementEngine defaultScheduledBankStatementAgreementEngine() {
        return new ScheduledBankStatementAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledBankStatementAgreementAdjuster(0.1),
                        new ScheduledBankStatementAgreementTaxRateOffsetAdjuster(1.73),
                        new PercentScheduledBankStatementAgreementAdjuster(-24.9))),
                new ArrayList<>(),
                0.7,
                41306.7);
    }
}
