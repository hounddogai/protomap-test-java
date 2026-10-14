package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;

/** A strict amortization record as the amortization team keeps it. */
public final class StrictAmortizationRecord {
    private String code;
    private final String title;
    private final String notes;
    private int retries;
    private final int quantity;
    private final double budget;
    private final boolean approved;
    private String reviewer;
    private final String unit;
    private StrictAmortizationRecordStatus status;

    public StrictAmortizationRecord(
            String code,
            String title,
            String notes,
            int retries,
            int quantity,
            double budget,
            boolean approved,
            String reviewer,
            String unit,
            StrictAmortizationRecordStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.retries = retries;
        this.quantity = quantity;
        this.budget = budget;
        this.approved = approved;
        this.reviewer = reviewer;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getUnit() {
        return unit;
    }

    public StrictAmortizationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAmortizationRecordStatus status) {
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

    public boolean canMoveTo(StrictAmortizationRecordStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictAmortizationRecordStatus.PUBLISHED || next == StrictAmortizationRecordStatus.RETIRED;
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

    public void moveTo(StrictAmortizationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict amortization record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict amortization record", code);
    }

    public double adjustedValue() {
        return Math.round((double) quantity * budget * 100.0) / 100.0;
    }

    public StrictAmortizationRecord copy() {
        return new StrictAmortizationRecord(
                code,
                title,
                notes,
                retries,
                quantity,
                budget,
                approved,
                reviewer,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
