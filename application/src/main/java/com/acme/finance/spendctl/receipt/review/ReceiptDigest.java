package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;

/** A receipt digest as the receipt team keeps it. */
public final class ReceiptDigest {
    private final String code;
    private final String label;
    private final String reviewer;
    private String entityCode;
    private final int priority;
    private int endsAt;
    private final String notes;
    private int limit;
    private final double exposure;
    private final double cost;
    private final int valueDate;
    private ReceiptDigestStatus status;

    public ReceiptDigest(
            String code,
            String label,
            String reviewer,
            String entityCode,
            int priority,
            int endsAt,
            String notes,
            int limit,
            double exposure,
            double cost,
            int valueDate,
            ReceiptDigestStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.entityCode = entityCode;
        this.priority = priority;
        this.endsAt = endsAt;
        this.notes = notes;
        this.limit = limit;
        this.exposure = exposure;
        this.cost = cost;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getPriority() {
        return priority;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getNotes() {
        return notes;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCost() {
        return cost;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ReceiptDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptDigestStatus status) {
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

    public boolean canMoveTo(ReceiptDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptDigestStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ReceiptDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) priority * (double) endsAt * 100.0) / 100.0;
    }

    public ReceiptDigest copy() {
        return new ReceiptDigest(
                code,
                label,
                reviewer,
                entityCode,
                priority,
                endsAt,
                notes,
                limit,
                exposure,
                cost,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
