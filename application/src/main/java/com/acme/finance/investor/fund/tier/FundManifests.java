package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;

public final class FundManifests {
    private FundManifests() {}

    /** Starts a fund manifest in status requested. */
    public static FundManifest newFundManifest(String code, String label) {
        return new FundManifest(code, label, new ArrayList<>(), "", 0, FundManifestStatus.REQUESTED);
    }
}
