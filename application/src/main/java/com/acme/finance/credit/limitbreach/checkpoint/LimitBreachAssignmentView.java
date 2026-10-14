package com.acme.finance.credit.limitbreach.checkpoint;

/** How screens and exports show a limit breach assignment. */
public record LimitBreachAssignmentView(
        String codeText,
        String name,
        String startsAt,
        String limitText,
        String currency,
        String floorValue,
        String checksum,
        String summary,
        String contactEmail,
        String visibleText,
        String label,
        String statusLabel) {}
