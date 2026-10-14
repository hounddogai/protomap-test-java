package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;

/** A credit line profile. Its code is unique within a tenant. */
public final class CreditLineProfile {
    private final String code;
    private String label;
    private int batchSize;
    private final int bookingDate;
    private int retries;
    private final int limit;
    private final int sequence;
    private final int tenorDays;
    private final int quantity;
    private final double approvalLimit;
    private CreditLineProfileStatus status;

    public CreditLineProfile(
            String code,
            String label,
            int batchSize,
            int bookingDate,
            int retries,
            int limit,
            int sequence,
            int tenorDays,
            int quantity,
            double approvalLimit,
            CreditLineProfileStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.bookingDate = bookingDate;
        this.retries = retries;
        this.limit = limit;
        this.sequence = sequence;
        this.tenorDays = tenorDays;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getLimit() {
        return limit;
    }

    public int getSequence() {
        return sequence;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CreditLineProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineProfileStatus status) {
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

    public boolean canMoveTo(CreditLineProfileStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CreditLineProfileStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round(((double) quantity + (double) batchSize) * 100.0) / 100.0;
    }

    public CreditLineProfile copy() {
        return new CreditLineProfile(
                code,
                label,
                batchSize,
                bookingDate,
                retries,
                limit,
                sequence,
                tenorDays,
                quantity,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
