package com.acme.finance.taxops.filing.request;

/** How screens and exports show a filing request. */
public record FilingRequestView(
        String code,
        String title,
        String locale,
        String checksum,
        String principalText,
        String contactEmail,
        String floorValue,
        String bookingDate,
        String quantity,
        String ratioText,
        String interestRateText,
        String statusLabel) {}
