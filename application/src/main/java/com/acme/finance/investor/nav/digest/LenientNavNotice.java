package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;

/** A lenient nav notice as the nav team keeps it. */
public final class LenientNavNotice {
    private final String code;
    private final String label;
    private final double interestRate;
    private final int sequence;
    private final String contactEmail;
    private final double minimum;
    private final int capacity;
    private final String entityCode;
    private LenientNavNoticeStatus status;

    public LenientNavNotice(
            String code,
            String label,
            double interestRate,
            int sequence,
            String contactEmail,
            double minimum,
            int capacity,
            String entityCode,
            LenientNavNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.contactEmail = contactEmail;
        this.minimum = minimum;
        this.capacity = capacity;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public LenientNavNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LenientNavNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientNavNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientNavNoticeStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == LenientNavNoticeStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == LenientNavNoticeStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LenientNavNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientNavNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient nav notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round((interestRate - (double) capacity) * 100.0) / 100.0;
    }

    public LenientNavNotice copy() {
        return new LenientNavNotice(
                code,
                label,
                interestRate,
                sequence,
                contactEmail,
                minimum,
                capacity,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
