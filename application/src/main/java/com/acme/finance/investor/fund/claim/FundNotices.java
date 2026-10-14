package com.acme.finance.investor.fund.claim;

import java.util.HashMap;

public final class FundNotices {
    private FundNotices() {}

    /** Starts a fund notice in status new. */
    public static FundNotice newFundNotice(String code, String label) {
        return new FundNotice(code, label, "", 0, new HashMap<>(), "", false, 0, "", FundNoticeStatus.NEW);
    }
}
