package com.acme.finance.taxops.provision.provisionprofile;

public final class ProvisionAdjustments {
    private ProvisionAdjustments() {}

    /** Starts a provision adjustment in status planned. */
    public static ProvisionAdjustment newProvisionAdjustment(String code, String name) {
        return new ProvisionAdjustment(code, name, 0, 0, "", 0, "", "", 0.0, ProvisionAdjustmentStatus.PLANNED);
    }
}
