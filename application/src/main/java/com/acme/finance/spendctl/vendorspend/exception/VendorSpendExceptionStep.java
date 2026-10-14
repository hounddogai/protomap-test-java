package com.acme.finance.spendctl.vendorspend.exception;

/** One step of the vendor spend exception calculation. */
public interface VendorSpendExceptionStep {
    String describe();

    double adjust(VendorSpendException item, double value);
}
