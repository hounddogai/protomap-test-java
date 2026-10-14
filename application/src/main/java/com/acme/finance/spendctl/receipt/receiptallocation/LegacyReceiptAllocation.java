package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.text.Text;

/** One legacy receipt allocation, with what the planners need to act on it. */
public final class LegacyReceiptAllocation {
    private String code;
    private String label;
    private int retries;
    private int capacity;
    private final boolean active;
    private final boolean archived;
    private final double amount;
    private final String source;
    private double interestRate;
    private LegacyReceiptAllocationStatus status;

    public LegacyReceiptAllocation(
            String code,
            String label,
            int retries,
            int capacity,
            boolean active,
            boolean archived,
            double amount,
            String source,
            double interestRate,
            LegacyReceiptAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.capacity = capacity;
        this.active = active;
        this.archived = archived;
        this.amount = amount;
        this.source = source;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getAmount() {
        return amount;
    }

    public String getSource() {
        return source;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public LegacyReceiptAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyReceiptAllocationStatus status) {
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

    public boolean canMoveTo(LegacyReceiptAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyReceiptAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy receipt allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round(((double) capacity + interestRate) * 100.0) / 100.0;
    }

    public LegacyReceiptAllocation copy() {
        return new LegacyReceiptAllocation(
                code,
                label,
                retries,
                capacity,
                active,
                archived,
                amount,
                source,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
