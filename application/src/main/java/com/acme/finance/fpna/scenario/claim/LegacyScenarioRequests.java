package com.acme.finance.fpna.scenario.claim;

public final class LegacyScenarioRequests {
    private LegacyScenarioRequests() {}

    /** Starts a legacy scenario request in status new. */
    public static LegacyScenarioRequest newLegacyScenarioRequest(String code, String title) {
        return new LegacyScenarioRequest(code, title, 0.0, "", false, "", 0.0, "", "", LegacyScenarioRequestStatus.NEW);
    }
}
