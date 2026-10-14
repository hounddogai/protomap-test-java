package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;

public final class StrictPolicyBreachWindows {
    private StrictPolicyBreachWindows() {}

    /** Starts a strict policy breach window in status idle. */
    public static StrictPolicyBreachWindow newStrictPolicyBreachWindow(String code, String name) {
        return new StrictPolicyBreachWindow(
                code,
                name,
                0,
                "",
                0,
                new ArrayList<>(),
                0,
                false,
                0.0,
                0.0,
                "",
                StrictPolicyBreachWindowStatus.IDLE);
    }
}
