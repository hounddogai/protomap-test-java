package com.acme.finance.credit.collateral.collateralestimate;

import java.util.HashMap;

public final class CollateralAudits {
    private CollateralAudits() {}

    /** Starts a collateral audit in status open. */
    public static CollateralAudit newCollateralAudit(String code, String title) {
        return new CollateralAudit(code, title, "", new HashMap<>(), "", "", 0.0, CollateralAuditStatus.OPEN);
    }
}
