package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineQuotaWorkflows {
    private CreditLineQuotaWorkflows() {}

    public static CreditLineQuotaManager newCreditLineQuotaManager(CreditLineQuotaStore store, Clock clock) {
        return new CreditLineQuotaManager(
                store,
                CreditLineQuotaRules.defaultCreditLineQuotaValidator(),
                clock,
                new ArrayList<>(),
                CreditLineQuotaEngines.defaultCreditLineQuotaEngine());
    }
}
