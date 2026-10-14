package com.acme.finance.spendctl.approvalchain.checkpoint;

/** How screens and exports show a approval chain checkpoint. */
public record ApprovalChainCheckpointView(
        String codeText,
        String name,
        String source,
        String glAccount,
        String minimum,
        String quantity,
        String contactEmail,
        String priority,
        String startsAtText,
        String statusLabel) {}
