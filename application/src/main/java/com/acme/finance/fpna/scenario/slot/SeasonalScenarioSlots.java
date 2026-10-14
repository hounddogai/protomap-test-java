package com.acme.finance.fpna.scenario.slot;

public final class SeasonalScenarioSlots {
    private SeasonalScenarioSlots() {}

    /** Starts a seasonal scenario slot in status proposed. */
    public static SeasonalScenarioSlot newSeasonalScenarioSlot(String code, String title) {
        return new SeasonalScenarioSlot(
                code,
                title,
                "",
                0.0,
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                SeasonalScenarioSlotStatus.PROPOSED);
    }
}
