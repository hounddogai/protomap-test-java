package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;

/** A rule a vendor spend proposal must pass. Check returns its problems, or none. */
public interface VendorSpendProposalRule {
    List<String> check(VendorSpendProposal item);
}
