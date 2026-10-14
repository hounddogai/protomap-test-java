package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.text.Text;

/** A validation draft. Its code is unique within a tenant. */
public final class ValidationDraft {
    private final String code;
    private final String name;
    private final String ownerId;
    private final int graceDays;
    private final double interestRate;
    private final String costCenter;
    private final int bookingDate;
    private final double weight;
    private final String label;
    private final int retries;
    private final double amount;
    private ValidationDraftStatus status;

    public ValidationDraft(
            String code,
            String name,
            String ownerId,
            int graceDays,
            double interestRate,
            String costCenter,
            int bookingDate,
            double weight,
            String label,
            int retries,
            double amount,
            ValidationDraftStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.graceDays = graceDays;
        this.interestRate = interestRate;
        this.costCenter = costCenter;
        this.bookingDate = bookingDate;
        this.weight = weight;
        this.label = label;
        this.retries = retries;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getWeight() {
        return weight;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public double getAmount() {
        return amount;
    }

    public ValidationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationDraftStatus status) {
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

    public boolean canMoveTo(ValidationDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ValidationDraftStatus.READY || next == ValidationDraftStatus.DRAINING;
            }
            case READY -> {
                return next == ValidationDraftStatus.DRAINING || next == ValidationDraftStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round((weight - (double) bookingDate) * 100.0) / 100.0;
    }

    public ValidationDraft copy() {
        return new ValidationDraft(
                code,
                name,
                ownerId,
                graceDays,
                interestRate,
                costCenter,
                bookingDate,
                weight,
                label,
                retries,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
