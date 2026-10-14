package com.acme.finance.investor.nav.template;

public final class NavExceptions {
    private NavExceptions() {}

    /** Starts a nav exception in status requested. */
    public static NavException newNavException(String code, String name) {
        return new NavException(code, name, "", 0, "", 0.0, "", NavExceptionStatus.REQUESTED);
    }
}
