package com.acme.finance.spendctl.vendorspend.request;

public final class VendorSpendRequests {
    private VendorSpendRequests() {}

    /** Starts a vendor spend request in status proposed. */
    public static VendorSpendRequest newVendorSpendRequest(String code, String name) {
        return new VendorSpendRequest(code, name, 0, 0, "", "", "", VendorSpendRequestStatus.PROPOSED);
    }
}
