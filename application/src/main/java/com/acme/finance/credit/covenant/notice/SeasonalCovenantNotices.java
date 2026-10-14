package com.acme.finance.credit.covenant.notice;

public final class SeasonalCovenantNotices {
    private SeasonalCovenantNotices() {}

    /** Starts a seasonal covenant notice in status requested. */
    public static SeasonalCovenantNotice newSeasonalCovenantNotice(String code, String name) {
        return new SeasonalCovenantNotice(code, name, 0, 0.0, 0, SeasonalCovenantNoticeStatus.REQUESTED);
    }
}
