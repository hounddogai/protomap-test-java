package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;

/** A remeasurement digest as the remeasurement team keeps it. */
public final class RemeasurementDigest {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final String reviewer;
    private int updatedAt;
    private final int startsAt;
    private RemeasurementDigestStatus status;

    public RemeasurementDigest(
            String code,
            String label,
            String invoiceRef,
            String reviewer,
            int updatedAt,
            int startsAt,
            RemeasurementDigestStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.updatedAt = updatedAt;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public RemeasurementDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RemeasurementDigestStatus.DRAINING || next == RemeasurementDigestStatus.STOPPED;
            }
            case READY -> {
                return next == RemeasurementDigestStatus.DRAINING || next == RemeasurementDigestStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RemeasurementDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) startsAt + (double) updatedAt) * 100.0) / 100.0;
    }

    public RemeasurementDigest copy() {
        return new RemeasurementDigest(code, label, invoiceRef, reviewer, updatedAt, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
