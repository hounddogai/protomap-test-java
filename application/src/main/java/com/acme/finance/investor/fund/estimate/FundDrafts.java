package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;

public final class FundDrafts {
    private FundDrafts() {}

    /** Starts a fund draft in status planned. */
    public static FundDraft newFundDraft(String code, String title) {
        return new FundDraft(code, title, "", new ArrayList<>(), "", "", 0.0, FundDraftStatus.PLANNED);
    }
}
