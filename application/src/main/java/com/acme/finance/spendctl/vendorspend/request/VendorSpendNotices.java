package com.acme.finance.spendctl.vendorspend.request;

public final class VendorSpendNotices {
    private VendorSpendNotices() {}

    /** Starts a vendor spend notice in status open. */
    public static VendorSpendNotice newVendorSpendNotice(String code, String label) {
        return new VendorSpendNotice(code, label, "", 0, false, "", "", 0, "", 0.0, VendorSpendNoticeStatus.OPEN);
    }
}
