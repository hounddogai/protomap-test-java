package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;

/** The record of a lenient lease slot and its current status. */
public final class LenientLeaseSlot {
    private String code;
    private String title;
    private final double cost;
    private final boolean approved;
    private int endsAt;
    private LenientLeaseSlotStatus status;

    public LenientLeaseSlot(
            String code,
            String title,
            double cost,
            boolean approved,
            int endsAt,
            LenientLeaseSlotStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.approved = approved;
        this.endsAt = endsAt;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public LenientLeaseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LenientLeaseSlotStatus status) {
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

    public boolean canMoveTo(LenientLeaseSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == LenientLeaseSlotStatus.SUSPENDED || next == LenientLeaseSlotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LenientLeaseSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LenientLeaseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient lease slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lenient lease slot", code);
    }

    public double projectedVolume() {
        return Math.round((cost - (double) endsAt) * 100.0) / 100.0;
    }

    public LenientLeaseSlot copy() {
        return new LenientLeaseSlot(code, title, cost, approved, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
