package com.acme.finance.investor.fund.assignment;

public final class FundTemplates {
    private FundTemplates() {}

    /** Starts a fund template in status created. */
    public static FundTemplate newFundTemplate(String code, String name) {
        return new FundTemplate(code, name, "", 0.0, false, FundTemplateStatus.CREATED);
    }
}
