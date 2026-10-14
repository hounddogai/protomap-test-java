package com.acme.finance.revrec.contract.review;

/** How screens and exports show a contract review. */
public record ContractReviewView(
        String code,
        String name,
        String updatedAt,
        String threshold,
        String tenorDaysText,
        String unitText,
        String discountText,
        String ownerIdText,
        String bookingDateText,
        String segmentText,
        String statusLabel) {}
