package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;

/** The record of a lenient vendor spend baseline and its current status. */
public final class LenientVendorSpendBaseline {
    private final String code;
    private String label;
    private final String notes;
    private final boolean active;
    private final double interestRate;
    private final String externalRef;
    private final int retries;
    private final String segment;
    private int updatedAt;
    private final String entityCode;
    private final String description;
    private LenientVendorSpendBaselineStatus status;

    public LenientVendorSpendBaseline(
            String code,
            String label,
            String notes,
            boolean active,
            double interestRate,
            String externalRef,
            int retries,
            String segment,
            int updatedAt,
            String entityCode,
            String description,
            LenientVendorSpendBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.active = active;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
        this.retries = retries;
        this.segment = segment;
        this.updatedAt = updatedAt;
        this.entityCode = entityCode;
        this.description = description;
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

    public String getNotes() {
        return notes;
    }

    public boolean isActive() {
        return active;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRetries() {
        return retries;
    }

    public String getSegment() {
        return segment;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getDescription() {
        return description;
    }

    public LenientVendorSpendBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LenientVendorSpendBaselineStatus status) {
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

    public boolean canMoveTo(LenientVendorSpendBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == LenientVendorSpendBaselineStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == LenientVendorSpendBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientVendorSpendBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient vendor spend baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round((interestRate + (double) retries) * 100.0) / 100.0;
    }

    public LenientVendorSpendBaseline copy() {
        return new LenientVendorSpendBaseline(
                code,
                label,
                notes,
                active,
                interestRate,
                externalRef,
                retries,
                segment,
                updatedAt,
                entityCode,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
