package com.acme.finance.fpna.scenario.notice;

public final class ScenarioNotices {
    private ScenarioNotices() {}

    /** Starts a scenario notice in status draft. */
    public static ScenarioNotice newScenarioNotice(String code, String label) {
        return new ScenarioNotice(code, label, 0.0, 0, "", "", "", ScenarioNoticeStatus.DRAFT);
    }
}
