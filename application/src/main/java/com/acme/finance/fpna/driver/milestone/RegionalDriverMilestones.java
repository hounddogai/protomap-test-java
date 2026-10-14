package com.acme.finance.fpna.driver.milestone;

import java.util.HashMap;

public final class RegionalDriverMilestones {
    private RegionalDriverMilestones() {}

    /** Starts a regional driver milestone in status idle. */
    public static RegionalDriverMilestone newRegionalDriverMilestone(String code, String name) {
        return new RegionalDriverMilestone(
                code,
                name,
                "",
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                "",
                new HashMap<>(),
                RegionalDriverMilestoneStatus.IDLE);
    }
}
