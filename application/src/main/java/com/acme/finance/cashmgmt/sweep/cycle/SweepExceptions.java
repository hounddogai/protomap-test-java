package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;

public final class SweepExceptions {
    private SweepExceptions() {}

    /** Starts a sweep exception in status new. */
    public static SweepException newSweepException(String code, String name) {
        return new SweepException(code, name, 0, "", 0, 0, 0, "", 0, "", new ArrayList<>(), SweepExceptionStatus.NEW);
    }
}
