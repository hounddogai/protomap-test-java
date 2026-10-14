package com.acme.finance.investor.fund.mapping;

public final class LegacyFundBaselines {
    private LegacyFundBaselines() {}

    /** Starts a legacy fund baseline in status planned. */
    public static LegacyFundBaseline newLegacyFundBaseline(String code, String title) {
        return new LegacyFundBaseline(code, title, 0.0, 0, 0.0, 0, 0.0, LegacyFundBaselineStatus.PLANNED);
    }
}
