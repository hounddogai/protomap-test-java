package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;

/** A fallback headcount plan slot as the headcount plan team keeps it. */
public final class FallbackHeadcountPlanSlot {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final boolean archived;
    private final String costCenter;
    private final int quantity;
    private FallbackHeadcountPlanSlotStatus status;

    public FallbackHeadcountPlanSlot(
            String code,
            String name,
            String fiscalPeriod,
            boolean archived,
            String costCenter,
            int quantity,
            FallbackHeadcountPlanSlotStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.archived = archived;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public FallbackHeadcountPlanSlotStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanSlotStatus status) {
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

    public boolean canMoveTo(FallbackHeadcountPlanSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FallbackHeadcountPlanSlotStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == FallbackHeadcountPlanSlotStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == FallbackHeadcountPlanSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackHeadcountPlanSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public FallbackHeadcountPlanSlot copy() {
        return new FallbackHeadcountPlanSlot(code, name, fiscalPeriod, archived, costCenter, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
