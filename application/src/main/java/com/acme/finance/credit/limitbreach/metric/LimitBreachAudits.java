package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;

public final class LimitBreachAudits {
    private LimitBreachAudits() {}

    /** Starts a limit breach audit in status idle. */
    public static LimitBreachAudit newLimitBreachAudit(String code, String title) {
        return new LimitBreachAudit(code, title, 0, 0.0, "", "", 0, new ArrayList<>(), LimitBreachAuditStatus.IDLE);
    }
}
