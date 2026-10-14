package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;

/** A lenient withholding slot. Its code is unique within a tenant. */
public final class LenientWithholdingSlot {
    private final String code;
    private final String label;
    private final double principal;
    private int updatedAt;
    private final double floorValue;
    private final int startsAt;
    private final double weight;
    private final String entityCode;
    private final int retries;
    private final String notes;
    private LenientWithholdingSlotStatus status;

    public LenientWithholdingSlot(
            String code,
            String label,
            double principal,
            int updatedAt,
            double floorValue,
            int startsAt,
            double weight,
            String entityCode,
            int retries,
            String notes,
            LenientWithholdingSlotStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.updatedAt = updatedAt;
        this.floorValue = floorValue;
        this.startsAt = startsAt;
        this.weight = weight;
        this.entityCode = entityCode;
        this.retries = retries;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public String getNotes() {
        return notes;
    }

    public LenientWithholdingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LenientWithholdingSlotStatus status) {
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

    public boolean canMoveTo(LenientWithholdingSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientWithholdingSlotStatus.EXPIRED;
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
                return next == LenientWithholdingSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientWithholdingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient withholding slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round((floorValue - principal) * 100.0) / 100.0;
    }

    public LenientWithholdingSlot copy() {
        return new LenientWithholdingSlot(
                code,
                label,
                principal,
                updatedAt,
                floorValue,
                startsAt,
                weight,
                entityCode,
                retries,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
