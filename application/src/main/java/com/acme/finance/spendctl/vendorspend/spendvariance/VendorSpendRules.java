package com.acme.finance.spendctl.vendorspend.spendvariance;

public final class VendorSpendRules {
    private VendorSpendRules() {}

    /** Starts a vendor spend rule in status planned. */
    public static VendorSpendRule newVendorSpendRule(String code, String name) {
        return new VendorSpendRule(code, name, 0.0, 0.0, 0, VendorSpendRuleStatus.PLANNED);
    }
}
