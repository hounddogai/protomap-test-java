package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;

public final class FilingBundles {
    private FilingBundles() {}

    /** Starts a filing bundle in status proposed. */
    public static FilingBundle newFilingBundle(String code, String name) {
        return new FilingBundle(code, name, 0, new ArrayList<>(), "", 0.0, "", FilingBundleStatus.PROPOSED);
    }
}
