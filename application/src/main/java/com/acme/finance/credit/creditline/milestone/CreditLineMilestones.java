package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;

public final class CreditLineMilestones {
    private CreditLineMilestones() {}

    /** Starts a credit line milestone in status new. */
    public static CreditLineMilestone newCreditLineMilestone(String code, String name) {
        return new CreditLineMilestone(code, name, 0.0, new ArrayList<>(), "", 0, CreditLineMilestoneStatus.NEW);
    }
}
