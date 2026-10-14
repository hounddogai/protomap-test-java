package com.acme.finance.fpna.driver.driverrule;

public final class DriverMilestones {
    private DriverMilestones() {}

    /** Starts a driver milestone in status new. */
    public static DriverMilestone newDriverMilestone(String code, String name) {
        return new DriverMilestone(code, name, "", 0, 0.0, "", 0.0, DriverMilestoneStatus.NEW);
    }
}
