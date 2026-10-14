package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;

public final class FilingPlans {
    private FilingPlans() {}

    /** Starts a filing plan in status draft. */
    public static FilingPlan newFilingPlan(String code, String label) {
        return new FilingPlan(code, label, 0, new ArrayList<>(), false, "", 0.0, FilingPlanStatus.DRAFT);
    }
}
