package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.HashMap;

public final class ProvisionEstimates {
    private ProvisionEstimates() {}

    /** Starts a provision estimate in status idle. */
    public static ProvisionEstimate newProvisionEstimate(String code, String label) {
        return new ProvisionEstimate(
                code,
                label,
                "",
                0,
                new HashMap<>(),
                0,
                new ArrayList<>(),
                ProvisionEstimateStatus.IDLE);
    }
}
