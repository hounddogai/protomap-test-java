package com.acme.finance.investor.nav.threshold;

public final class NavTemplates {
    private NavTemplates() {}

    /** Starts a nav template in status requested. */
    public static NavTemplate newNavTemplate(String code, String name) {
        return new NavTemplate(code, name, "", "", 0.0, "", 0.0, false, 0, NavTemplateStatus.REQUESTED);
    }
}
