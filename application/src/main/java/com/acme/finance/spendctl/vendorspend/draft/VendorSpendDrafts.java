package com.acme.finance.spendctl.vendorspend.draft;

public final class VendorSpendDrafts {
    private VendorSpendDrafts() {}

    /** Starts a vendor spend draft in status new. */
    public static VendorSpendDraft newVendorSpendDraft(String code, String title) {
        return new VendorSpendDraft(code, title, 0.0, 0, 0.0, 0.0, false, 0.0, "", VendorSpendDraftStatus.NEW);
    }
}
