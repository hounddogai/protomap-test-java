package com.acme.finance.investor.nav.navdigest;

import java.util.HashMap;

public final class PendingNavExceptions {
    private PendingNavExceptions() {}

    /** Starts a pending nav exception in status draft. */
    public static PendingNavException newPendingNavException(String code, String title) {
        return new PendingNavException(code, title, 0, "", new HashMap<>(), PendingNavExceptionStatus.DRAFT);
    }
}
