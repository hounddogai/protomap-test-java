package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;

/** A tiered credit line assignment. Its code is unique within a tenant. */
public final class TieredCreditLineAssignment {
    private String code;
    private final String name;
    private String contactEmail;
    private final String unit;
    private final int capacity;
    private final String label;
    private final double discount;
    private TieredCreditLineAssignmentStatus status;

    public TieredCreditLineAssignment(
            String code,
            String name,
            String contactEmail,
            String unit,
            int capacity,
            String label,
            double discount,
            TieredCreditLineAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.unit = unit;
        this.capacity = capacity;
        this.label = label;
        this.discount = discount;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getUnit() {
        return unit;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public TieredCreditLineAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCreditLineAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredCreditLineAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TieredCreditLineAssignmentStatus.COMPLETED || next == TieredCreditLineAssignmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredCreditLineAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered credit line assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round((discount - (double) capacity) * 100.0) / 100.0;
    }

    public TieredCreditLineAssignment copy() {
        return new TieredCreditLineAssignment(code, name, contactEmail, unit, capacity, label, discount, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
