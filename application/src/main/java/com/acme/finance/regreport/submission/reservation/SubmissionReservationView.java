package com.acme.finance.regreport.submission.reservation;

/** How screens and exports show a submission reservation. */
public record SubmissionReservationView(
        String codeText,
        String name,
        String description,
        String contactEmail,
        String category,
        String segment,
        String windowDays,
        String reviewer,
        String notes,
        String locale,
        String statusLabel) {}
