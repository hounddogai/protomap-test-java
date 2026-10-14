package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;

public final class CappedSweepTemplates {
    private CappedSweepTemplates() {}

    /** Starts a capped sweep template in status requested. */
    public static CappedSweepTemplate newCappedSweepTemplate(String code, String title) {
        return new CappedSweepTemplate(code, title, 0.0, new ArrayList<>(), 0, "", CappedSweepTemplateStatus.REQUESTED);
    }
}
