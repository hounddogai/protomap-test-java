package com.acme.finance.spendctl.vendorspend.variance;

/** How screens and exports show a vendor spend reservation. */
public record VendorSpendReservationView(
        String code,
        String label,
        String glAccount,
        String sequence,
        String name,
        String valueDateText,
        String statusLabel) {}
