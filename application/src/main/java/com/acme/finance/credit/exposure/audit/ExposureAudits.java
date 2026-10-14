package com.acme.finance.credit.exposure.audit;

import java.util.HashMap;

public final class ExposureAudits {
    private ExposureAudits() {}

    /** Starts a exposure audit in status created. */
    public static ExposureAudit newExposureAudit(String code, String label) {
        return new ExposureAudit(code, label, new HashMap<>(), "", "", 0.0, "", 0.0, 0.0, ExposureAuditStatus.CREATED);
    }
}
