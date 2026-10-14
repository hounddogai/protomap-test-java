package com.acme.finance.credit.exposure.threshold;

public final class ExposureNotices {
    private ExposureNotices() {}

    /** Starts a exposure notice in status new. */
    public static ExposureNotice newExposureNotice(String code, String title) {
        return new ExposureNotice(code, title, 0, 0.0, 0.0, "", ExposureNoticeStatus.NEW);
    }
}
