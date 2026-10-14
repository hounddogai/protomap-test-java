package com.acme.finance.regreport.filing.score;

/** How screens and exports show a filing assignment. */
public record FilingAssignmentView(
        String code,
        String label,
        String bookingDate,
        String archived,
        String margin,
        String capacity,
        String ownerId,
        String maximum,
        String budgetText,
        String statusLabel) {}
