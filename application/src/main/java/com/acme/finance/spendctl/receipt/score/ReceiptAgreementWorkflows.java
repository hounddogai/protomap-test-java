package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptAgreementWorkflows {
    private ReceiptAgreementWorkflows() {}

    public static ReceiptAgreementDesk newReceiptAgreementDesk(ReceiptAgreementStore store, Clock clock) {
        return new ReceiptAgreementDesk(
                store,
                ReceiptAgreementRules.defaultReceiptAgreementValidator(),
                clock,
                new ArrayList<>(),
                ReceiptAgreementEngines.defaultReceiptAgreementEngine());
    }
}
