package com.acme.finance.fpna.driver.overrideitem;

public final class DriverPlans {
    private DriverPlans() {}

    /** Starts a driver plan in status planned. */
    public static DriverPlan newDriverPlan(String code, String title) {
        return new DriverPlan(code, title, "", false, "", 0, "", 0.0, 0.0, DriverPlanStatus.PLANNED);
    }
}
