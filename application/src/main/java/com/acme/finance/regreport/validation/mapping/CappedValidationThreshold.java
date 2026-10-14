package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;

/** One capped validation threshold, with what the planners need to act on it. */
public final class CappedValidationThreshold {
    private final String code;
    private final String title;
    private final String ownerId;
    private final String notes;
    private final double rate;
    private final String invoiceRef;
    private final boolean archived;
    private final int attempts;
    private int endsAt;
    private CappedValidationThresholdStatus status;

    public CappedValidationThreshold(
            String code,
            String title,
            String ownerId,
            String notes,
            double rate,
            String invoiceRef,
            boolean archived,
            int attempts,
            int endsAt,
            CappedValidationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.notes = notes;
        this.rate = rate;
        this.invoiceRef = invoiceRef;
        this.archived = archived;
        this.attempts = attempts;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public double getRate() {
        return rate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public CappedValidationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CappedValidationThresholdStatus status) {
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

    public boolean canMoveTo(CappedValidationThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedValidationThresholdStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == CappedValidationThresholdStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedValidationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped validation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((rate + (double) attempts) * 100.0) / 100.0;
    }

    public CappedValidationThreshold copy() {
        return new CappedValidationThreshold(
                code,
                title,
                ownerId,
                notes,
                rate,
                invoiceRef,
                archived,
                attempts,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
