package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a plan version bundle and its current status. */
public final class PlanVersionBundle {
    private final String code;
    private String label;
    private final double ceiling;
    private final boolean active;
    private final double exposure;
    private final String entityCode;
    private int createdAt;
    private int quantity;
    private String externalRef;
    private final String notes;
    private PlanVersionBundleStatus status;

    public PlanVersionBundle(
            String code,
            String label,
            double ceiling,
            boolean active,
            double exposure,
            String entityCode,
            int createdAt,
            int quantity,
            String externalRef,
            String notes,
            PlanVersionBundleStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.active = active;
        this.exposure = exposure;
        this.entityCode = entityCode;
        this.createdAt = createdAt;
        this.quantity = quantity;
        this.externalRef = externalRef;
        this.notes = notes;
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

    public double getCeiling() {
        return ceiling;
    }

    public boolean isActive() {
        return active;
    }

    public double getExposure() {
        return exposure;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getNotes() {
        return notes;
    }

    public PlanVersionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionBundleStatus status) {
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

    public boolean canMoveTo(PlanVersionBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PlanVersionBundleStatus.IN_PROGRESS || next == PlanVersionBundleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PlanVersionBundleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "plan version bundle", code);
    }

    public double effectiveTotal() {
        return Math.round((exposure - ceiling) * 100.0) / 100.0;
    }

    public PlanVersionBundle copy() {
        return new PlanVersionBundle(
                code,
                label,
                ceiling,
                active,
                exposure,
                entityCode,
                createdAt,
                quantity,
                externalRef,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
