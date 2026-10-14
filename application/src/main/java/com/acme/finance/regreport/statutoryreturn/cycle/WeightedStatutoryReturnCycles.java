package com.acme.finance.regreport.statutoryreturn.cycle;

public final class WeightedStatutoryReturnCycles {
    private WeightedStatutoryReturnCycles() {}

    /** Starts a weighted statutory return cycle in status planned. */
    public static WeightedStatutoryReturnCycle newWeightedStatutoryReturnCycle(String code, String label) {
        return new WeightedStatutoryReturnCycle(
                code,
                label,
                0,
                0.0,
                0,
                "",
                0,
                0,
                "",
                WeightedStatutoryReturnCycleStatus.PLANNED);
    }
}
