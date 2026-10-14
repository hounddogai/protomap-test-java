package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;

public final class ScenarioSlots {
    private ScenarioSlots() {}

    /** Starts a scenario slot in status draft. */
    public static ScenarioSlot newScenarioSlot(String code, String name) {
        return new ScenarioSlot(code, name, 0, "", new ArrayList<>(), 0, ScenarioSlotStatus.DRAFT);
    }
}
