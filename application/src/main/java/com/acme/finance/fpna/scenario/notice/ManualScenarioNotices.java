package com.acme.finance.fpna.scenario.notice;

public final class ManualScenarioNotices {
    private ManualScenarioNotices() {}

    /** Starts a manual scenario notice in status idle. */
    public static ManualScenarioNotice newManualScenarioNotice(String code, String name) {
        return new ManualScenarioNotice(code, name, 0.0, "", 0, 0, ManualScenarioNoticeStatus.IDLE);
    }
}
