package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;

public final class SweepTemplates {
    private SweepTemplates() {}

    /** Starts a sweep template in status idle. */
    public static SweepTemplate newSweepTemplate(String code, String title) {
        return new SweepTemplate(code, title, 0, 0, "", 0, 0, 0.0, 0, new ArrayList<>(), 0.0, SweepTemplateStatus.IDLE);
    }
}
