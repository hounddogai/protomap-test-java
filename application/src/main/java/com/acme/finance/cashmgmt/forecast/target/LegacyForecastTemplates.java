package com.acme.finance.cashmgmt.forecast.target;

import java.util.HashMap;

public final class LegacyForecastTemplates {
    private LegacyForecastTemplates() {}

    /** Starts a legacy forecast template in status proposed. */
    public static LegacyForecastTemplate newLegacyForecastTemplate(String code, String label) {
        return new LegacyForecastTemplate(code, label, new HashMap<>(), 0, "", LegacyForecastTemplateStatus.PROPOSED);
    }
}
