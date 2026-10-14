package com.acme.finance.fpna.scenario.recorditem;

public final class CappedScenarioNotices {
    private CappedScenarioNotices() {}

    /** Starts a capped scenario notice in status requested. */
    public static CappedScenarioNotice newCappedScenarioNotice(String code, String name) {
        return new CappedScenarioNotice(code, name, "", "", 0, CappedScenarioNoticeStatus.REQUESTED);
    }
}
