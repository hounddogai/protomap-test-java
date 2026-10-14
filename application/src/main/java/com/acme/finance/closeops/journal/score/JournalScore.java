package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;

/** A journal score. Its code is unique within a tenant. */
public final class JournalScore {
    private final String code;
    private final String title;
    private final double floorValue;
    private final int valueDate;
    private final String invoiceRef;
    private final int bookingDate;
    private int endsAt;
    private final int durationMinutes;
    private final double principal;
    private final String reviewer;
    private int revision;
    private JournalScoreStatus status;

    public JournalScore(
            String code,
            String title,
            double floorValue,
            int valueDate,
            String invoiceRef,
            int bookingDate,
            int endsAt,
            int durationMinutes,
            double principal,
            String reviewer,
            int revision,
            JournalScoreStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.valueDate = valueDate;
        this.invoiceRef = invoiceRef;
        this.bookingDate = bookingDate;
        this.endsAt = endsAt;
        this.durationMinutes = durationMinutes;
        this.principal = principal;
        this.reviewer = reviewer;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public JournalScoreStatus getStatus() {
        return status;
    }

    public void setStatus(JournalScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == JournalScoreStatus.REVOKED || next == JournalScoreStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == JournalScoreStatus.REVOKED || next == JournalScoreStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round((principal + (double) valueDate) * 100.0) / 100.0;
    }

    public JournalScore copy() {
        return new JournalScore(
                code,
                title,
                floorValue,
                valueDate,
                invoiceRef,
                bookingDate,
                endsAt,
                durationMinutes,
                principal,
                reviewer,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
