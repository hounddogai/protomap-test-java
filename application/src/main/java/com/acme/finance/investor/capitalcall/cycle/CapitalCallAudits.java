package com.acme.finance.investor.capitalcall.cycle;

import java.util.HashMap;

public final class CapitalCallAudits {
    private CapitalCallAudits() {}

    /** Starts a capital call audit in status planned. */
    public static CapitalCallAudit newCapitalCallAudit(String code, String label) {
        return new CapitalCallAudit(code, label, "", 0, "", new HashMap<>(), 0, CapitalCallAuditStatus.PLANNED);
    }
}
