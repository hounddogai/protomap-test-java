package com.acme.finance.regreport.template.manifest;

public final class RegionalTemplateTiers {
    private RegionalTemplateTiers() {}

    /** Starts a regional template tier in status open. */
    public static RegionalTemplateTier newRegionalTemplateTier(String code, String name) {
        return new RegionalTemplateTier(code, name, 0.0, "", false, 0.0, RegionalTemplateTierStatus.OPEN);
    }
}
