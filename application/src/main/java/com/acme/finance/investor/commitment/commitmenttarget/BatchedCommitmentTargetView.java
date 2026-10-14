package com.acme.finance.investor.commitment.commitmenttarget;

/** How screens and exports show a batched commitment target. */
public record BatchedCommitmentTargetView(
        String codeText,
        String title,
        String invoiceRef,
        String ceiling,
        String endsAt,
        String locale,
        String statusLabel) {}
