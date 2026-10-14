package com.acme.finance.regreport.statutoryreturn.template;

public final class StatutoryReturnCycles {
    private StatutoryReturnCycles() {}

    /** Starts a statutory return cycle in status requested. */
    public static StatutoryReturnCycle newStatutoryReturnCycle(String code, String name) {
        return new StatutoryReturnCycle(code, name, 0.0, "", "", 0, "", StatutoryReturnCycleStatus.REQUESTED);
    }
}
