package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;

public final class ProvisionRequests {
    private ProvisionRequests() {}

    /** Starts a provision request in status planned. */
    public static ProvisionRequest newProvisionRequest(String code, String label) {
        return new ProvisionRequest(code, label, 0.0, 0, new ArrayList<>(), "", "", "", ProvisionRequestStatus.PLANNED);
    }
}
