package com.acme.finance.spendctl.vendorspend.window;

public final class VendorSpendProposals {
    private VendorSpendProposals() {}

    /** Starts a vendor spend proposal in status proposed. */
    public static VendorSpendProposal newVendorSpendProposal(String code, String title) {
        return new VendorSpendProposal(code, title, false, "", 0, VendorSpendProposalStatus.PROPOSED);
    }
}
