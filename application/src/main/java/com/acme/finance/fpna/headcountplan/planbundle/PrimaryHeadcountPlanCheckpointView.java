package com.acme.finance.fpna.headcountplan.planbundle;

/** How screens and exports show a primary headcount plan checkpoint. */
public record PrimaryHeadcountPlanCheckpointView(
        String codeText,
        String titleText,
        String description,
        String budgetText,
        String score,
        String approvedText,
        String ledgerCodeText,
        String sequence,
        String visible,
        String checksum,
        String archived,
        String statusLabel) {}
