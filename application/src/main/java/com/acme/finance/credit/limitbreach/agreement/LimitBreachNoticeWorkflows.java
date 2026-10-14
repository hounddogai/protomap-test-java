package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachNoticeWorkflows {
    private LimitBreachNoticeWorkflows() {}

    public static LimitBreachNoticeService newLimitBreachNoticeService(LimitBreachNoticeStore store, Clock clock) {
        return new LimitBreachNoticeService(
                store,
                LimitBreachNoticeRules.defaultLimitBreachNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
