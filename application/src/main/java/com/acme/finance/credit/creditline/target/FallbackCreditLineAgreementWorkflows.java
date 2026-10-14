package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackCreditLineAgreementWorkflows {
    private FallbackCreditLineAgreementWorkflows() {}

    public static FallbackCreditLineAgreementDesk newFallbackCreditLineAgreementDesk(FallbackCreditLineAgreementStore store, Clock clock, Registry flags) {
        return new FallbackCreditLineAgreementDesk(
                store,
                FallbackCreditLineAgreementRules.defaultFallbackCreditLineAgreementValidator(),
                clock,
                new ArrayList<>(),
                FallbackCreditLineAgreementEngines.defaultFallbackCreditLineAgreementEngine(flags));
    }
}
