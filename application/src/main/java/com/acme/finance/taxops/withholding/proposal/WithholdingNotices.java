package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;

public final class WithholdingNotices {
    private WithholdingNotices() {}

    /** Starts a withholding notice in status requested. */
    public static WithholdingNotice newWithholdingNotice(String code, String title) {
        return new WithholdingNotice(code, title, "", 0, "", "", new ArrayList<>(), WithholdingNoticeStatus.REQUESTED);
    }
}
