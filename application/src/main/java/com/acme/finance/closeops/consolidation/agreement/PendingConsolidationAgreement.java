package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.text.Text;

/** A pending consolidation agreement. Its code is unique within a tenant. */
public final class PendingConsolidationAgreement {
    private final String code;
    private final String title;
    private final String contactEmail;
    private final String checksum;
    private final int bookingDate;
    private final double maximum;
    private final boolean visible;
    private final int durationMinutes;
    private PendingConsolidationAgreementStatus status;

    public PendingConsolidationAgreement(
            String code,
            String title,
            String contactEmail,
            String checksum,
            int bookingDate,
            double maximum,
            boolean visible,
            int durationMinutes,
            PendingConsolidationAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.checksum = checksum;
        this.bookingDate = bookingDate;
        this.maximum = maximum;
        this.visible = visible;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public PendingConsolidationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PendingConsolidationAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingConsolidationAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingConsolidationAgreementStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PendingConsolidationAgreementStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == PendingConsolidationAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingConsolidationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending consolidation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending consolidation agreement", code);
    }

    public double projectedTotal() {
        return Math.round(((double) bookingDate - (double) durationMinutes) * 100.0) / 100.0;
    }

    public PendingConsolidationAgreement copy() {
        return new PendingConsolidationAgreement(
                code,
                title,
                contactEmail,
                checksum,
                bookingDate,
                maximum,
                visible,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
