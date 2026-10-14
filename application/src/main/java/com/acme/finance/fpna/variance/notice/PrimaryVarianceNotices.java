package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;

public final class PrimaryVarianceNotices {
    private PrimaryVarianceNotices() {}

    /** Starts a primary variance notice in status created. */
    public static PrimaryVarianceNotice newPrimaryVarianceNotice(String code, String title) {
        return new PrimaryVarianceNotice(
                code,
                title,
                0,
                "",
                0,
                "",
                "",
                "",
                new ArrayList<>(),
                "",
                PrimaryVarianceNoticeStatus.CREATED);
    }
}
