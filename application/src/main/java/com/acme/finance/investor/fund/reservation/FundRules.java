package com.acme.finance.investor.fund.reservation;

public final class FundRules {
    private FundRules() {}

    /** Starts a fund rule in status planned. */
    public static FundRule newFundRule(String code, String name) {
        return new FundRule(code, name, 0, 0.0, "", "", "", "", "", "", 0, FundRuleStatus.PLANNED);
    }
}
