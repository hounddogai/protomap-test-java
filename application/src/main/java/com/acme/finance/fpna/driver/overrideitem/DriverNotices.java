package com.acme.finance.fpna.driver.overrideitem;

public final class DriverNotices {
    private DriverNotices() {}

    /** Starts a driver notice in status new. */
    public static DriverNotice newDriverNotice(String code, String label) {
        return new DriverNotice(code, label, "", 0, false, DriverNoticeStatus.NEW);
    }
}
