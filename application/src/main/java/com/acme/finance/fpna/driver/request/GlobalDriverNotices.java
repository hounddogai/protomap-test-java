package com.acme.finance.fpna.driver.request;

public final class GlobalDriverNotices {
    private GlobalDriverNotices() {}

    /** Starts a global driver notice in status requested. */
    public static GlobalDriverNotice newGlobalDriverNotice(String code, String label) {
        return new GlobalDriverNotice(code, label, "", 0, 0.0, "", 0, 0, GlobalDriverNoticeStatus.REQUESTED);
    }
}
