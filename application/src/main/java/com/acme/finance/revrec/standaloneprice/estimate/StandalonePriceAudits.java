package com.acme.finance.revrec.standaloneprice.estimate;

public final class StandalonePriceAudits {
    private StandalonePriceAudits() {}

    /** Starts a standalone price audit in status requested. */
    public static StandalonePriceAudit newStandalonePriceAudit(String code, String title) {
        return new StandalonePriceAudit(code, title, "", "", 0, 0, 0, "", StandalonePriceAuditStatus.REQUESTED);
    }
}
