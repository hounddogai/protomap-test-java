package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;

public final class DistributionRequests {
    private DistributionRequests() {}

    /** Starts a distribution request in status proposed. */
    public static DistributionRequest newDistributionRequest(String code, String label) {
        return new DistributionRequest(code, label, "", new ArrayList<>(), 0, DistributionRequestStatus.PROPOSED);
    }
}
