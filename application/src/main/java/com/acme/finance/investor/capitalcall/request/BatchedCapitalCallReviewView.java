package com.acme.finance.investor.capitalcall.request;

/** How screens and exports show a batched capital call review. */
public record BatchedCapitalCallReviewView(
        String code,
        String title,
        String category,
        String principalText,
        String statusLabel) {}
