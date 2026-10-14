package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;

public final class FilingMappings {
    private FilingMappings() {}

    /** Starts a filing mapping in status new. */
    public static FilingMapping newFilingMapping(String code, String label) {
        return new FilingMapping(code, label, "", 0.0, "", new ArrayList<>(), 0, 0.0, FilingMappingStatus.NEW);
    }
}
