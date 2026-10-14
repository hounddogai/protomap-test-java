package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;

public final class StatutoryReturnNotices {
    private StatutoryReturnNotices() {}

    /** Starts a statutory return notice in status new. */
    public static StatutoryReturnNotice newStatutoryReturnNotice(String code, String name) {
        return new StatutoryReturnNotice(
                code,
                name,
                0.0,
                0,
                0.0,
                0,
                false,
                new ArrayList<>(),
                0,
                "",
                StatutoryReturnNoticeStatus.NEW);
    }
}
