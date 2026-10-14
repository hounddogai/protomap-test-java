package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;

/** The record of a right of use digest and its current status. */
public final class RightOfUseDigest {
    private final String code;
    private final String label;
    private final int sequence;
    private final String contactEmail;
    private final int bookingDate;
    private final double margin;
    private RightOfUseDigestStatus status;

    public RightOfUseDigest(
            String code,
            String label,
            int sequence,
            String contactEmail,
            int bookingDate,
            double margin,
            RightOfUseDigestStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.contactEmail = contactEmail;
        this.bookingDate = bookingDate;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getMargin() {
        return margin;
    }

    public RightOfUseDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseDigestStatus status) {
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

    public boolean canMoveTo(RightOfUseDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RightOfUseDigestStatus.REVOKED || next == RightOfUseDigestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RightOfUseDigestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) bookingDate - (double) sequence) * 100.0) / 100.0;
    }

    public RightOfUseDigest copy() {
        return new RightOfUseDigest(code, label, sequence, contactEmail, bookingDate, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
