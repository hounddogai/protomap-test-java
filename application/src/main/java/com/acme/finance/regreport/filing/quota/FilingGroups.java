package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.HashMap;

public final class FilingGroups {
    private FilingGroups() {}

    /** Starts a filing group in status proposed. */
    public static FilingGroup newFilingGroup(String code, String title) {
        return new FilingGroup(
                code,
                title,
                0,
                "",
                0.0,
                "",
                new ArrayList<>(),
                new HashMap<>(),
                0.0,
                FilingGroupStatus.PROPOSED);
    }
}
