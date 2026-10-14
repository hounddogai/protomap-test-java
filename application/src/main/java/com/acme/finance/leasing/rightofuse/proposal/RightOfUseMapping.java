package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;

/** One right of use mapping, with what the planners need to act on it. */
public final class RightOfUseMapping {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final double floorValue;
    private int startsAt;
    private RightOfUseMappingStatus status;

    public RightOfUseMapping(
            String code,
            String label,
            String invoiceRef,
            double floorValue,
            int startsAt,
            RightOfUseMappingStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.floorValue = floorValue;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public RightOfUseMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RightOfUseMappingStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RightOfUseMappingStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round((floorValue + (double) startsAt) * 100.0) / 100.0;
    }

    public RightOfUseMapping copy() {
        return new RightOfUseMapping(code, label, invoiceRef, floorValue, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
