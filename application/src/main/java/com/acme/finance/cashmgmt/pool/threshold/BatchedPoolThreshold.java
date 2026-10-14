package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a batched pool threshold and its current status. */
public final class BatchedPoolThreshold {
    private String code;
    private String name;
    private String ownerId;
    private final String entityCode;
    private final String label;
    private final String reviewer;
    private double amount;
    private final int bookingDate;
    private final double ceiling;
    private int quantity;
    private final String contactEmail;
    private BatchedPoolThresholdStatus status;

    public BatchedPoolThreshold(
            String code,
            String name,
            String ownerId,
            String entityCode,
            String label,
            String reviewer,
            double amount,
            int bookingDate,
            double ceiling,
            int quantity,
            String contactEmail,
            BatchedPoolThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.label = label;
        this.reviewer = reviewer;
        this.amount = amount;
        this.bookingDate = bookingDate;
        this.ceiling = ceiling;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public BatchedPoolThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPoolThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedPoolThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedPoolThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedPoolThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched pool threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round((double) bookingDate * ceiling * 100.0) / 100.0;
    }

    public BatchedPoolThreshold copy() {
        return new BatchedPoolThreshold(
                code,
                name,
                ownerId,
                entityCode,
                label,
                reviewer,
                amount,
                bookingDate,
                ceiling,
                quantity,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
