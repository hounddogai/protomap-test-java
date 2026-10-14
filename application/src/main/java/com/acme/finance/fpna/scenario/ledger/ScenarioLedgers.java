package com.acme.finance.fpna.scenario.ledger;

public final class ScenarioLedgers {
    private ScenarioLedgers() {}

    /** Starts a scenario ledger in status idle. */
    public static ScenarioLedger newScenarioLedger(String code, String title) {
        return new ScenarioLedger(code, title, "", "", "", 0, 0.0, false, 0, false, 0, ScenarioLedgerStatus.IDLE);
    }
}
