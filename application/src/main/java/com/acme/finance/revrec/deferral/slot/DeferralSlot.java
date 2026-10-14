package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;

/** One deferral slot, with what the planners need to act on it. */
public final class DeferralSlot {
    private String code;
    private final String title;
    private final boolean approved;
    private String segment;
    private final String unit;
    private final int quantity;
    private DeferralSlotStatus status;

    public DeferralSlot(
            String code,
            String title,
            boolean approved,
            String segment,
            String unit,
            int quantity,
            DeferralSlotStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.segment = segment;
        this.unit = unit;
        this.quantity = quantity;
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

    public boolean isApproved() {
        return approved;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public DeferralSlotStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralSlotStatus status) {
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

    public boolean canMoveTo(DeferralSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == DeferralSlotStatus.REVOKED || next == DeferralSlotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == DeferralSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DeferralSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public DeferralSlot copy() {
        return new DeferralSlot(code, title, approved, segment, unit, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
