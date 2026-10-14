package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;

public final class VarianceNotices {
    private VarianceNotices() {}

    /** Starts a variance notice in status planned. */
    public static VarianceNotice newVarianceNotice(String code, String title) {
        return new VarianceNotice(
                code,
                title,
                "",
                "",
                0.0,
                0,
                0.0,
                "",
                new ArrayList<>(),
                0.0,
                "",
                VarianceNoticeStatus.PLANNED);
    }
}
