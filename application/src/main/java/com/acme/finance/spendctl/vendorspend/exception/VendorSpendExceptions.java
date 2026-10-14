package com.acme.finance.spendctl.vendorspend.exception;

public final class VendorSpendExceptions {
    private VendorSpendExceptions() {}

    /** Starts a vendor spend exception in status idle. */
    public static VendorSpendException newVendorSpendException(String code, String name) {
        return new VendorSpendException(code, name, 0.0, "", "", "", 0, "", 0, "", VendorSpendExceptionStatus.IDLE);
    }
}
