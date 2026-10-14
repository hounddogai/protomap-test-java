package com.acme.finance.leasing.rightofuse.manifest;

public final class RightOfUseNotices {
    private RightOfUseNotices() {}

    /** Starts a right of use notice in status new. */
    public static RightOfUseNotice newRightOfUseNotice(String code, String label) {
        return new RightOfUseNotice(code, label, 0.0, 0.0, 0.0, RightOfUseNoticeStatus.NEW);
    }
}
