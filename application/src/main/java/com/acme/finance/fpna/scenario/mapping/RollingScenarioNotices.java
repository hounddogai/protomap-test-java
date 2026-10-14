package com.acme.finance.fpna.scenario.mapping;

public final class RollingScenarioNotices {
    private RollingScenarioNotices() {}

    /** Starts a rolling scenario notice in status requested. */
    public static RollingScenarioNotice newRollingScenarioNotice(String code, String name) {
        return new RollingScenarioNotice(
                code,
                name,
                0.0,
                0.0,
                "",
                0,
                "",
                0.0,
                0.0,
                RollingScenarioNoticeStatus.REQUESTED);
    }
}
