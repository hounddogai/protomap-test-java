package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.text.Text;

/** A strict remeasurement plan. Its code is unique within a tenant. */
public final class StrictRemeasurementPlan {
    private final String code;
    private final String name;
    private int expiresAt;
    private final boolean approved;
    private final String reviewer;
    private final String invoiceRef;
    private StrictRemeasurementPlanStatus status;

    public StrictRemeasurementPlan(
            String code,
            String name,
            int expiresAt,
            boolean approved,
            String reviewer,
            String invoiceRef,
            StrictRemeasurementPlanStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.approved = approved;
        this.reviewer = reviewer;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public StrictRemeasurementPlanStatus getStatus() {
        return status;
    }

    public void setStatus(StrictRemeasurementPlanStatus status) {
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

    public boolean canMoveTo(StrictRemeasurementPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictRemeasurementPlanStatus.GRANTED || next == StrictRemeasurementPlanStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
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

    public void moveTo(StrictRemeasurementPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict remeasurement plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict remeasurement plan", code);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public StrictRemeasurementPlan copy() {
        return new StrictRemeasurementPlan(code, name, expiresAt, approved, reviewer, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
