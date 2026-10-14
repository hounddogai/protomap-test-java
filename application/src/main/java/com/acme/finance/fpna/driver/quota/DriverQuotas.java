package com.acme.finance.fpna.driver.quota;

public final class DriverQuotas {
    private DriverQuotas() {}

    /** Starts a driver quota in status draft. */
    public static DriverQuota newDriverQuota(String code, String title) {
        return new DriverQuota(code, title, 0, "", false, 0, "", 0, 0, DriverQuotaStatus.DRAFT);
    }
}
