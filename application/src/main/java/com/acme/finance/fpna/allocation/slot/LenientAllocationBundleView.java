package com.acme.finance.fpna.allocation.slot;

/** How screens and exports show a lenient allocation bundle. */
public record LenientAllocationBundleView(
        String code,
        String title,
        String endsAt,
        String discountText,
        String taxRate,
        String updatedAt,
        String approved,
        String valueDateText,
        String checksum,
        String statusLabel) {}
