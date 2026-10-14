package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;

/** A lease reservation as the lease team keeps it. */
public final class LeaseReservation {
    private final String code;
    private final String name;
    private final double discount;
    private final double amount;
    private int endsAt;
    private final double approvalLimit;
    private LeaseReservationStatus status;

    public LeaseReservation(
            String code,
            String name,
            double discount,
            double amount,
            int endsAt,
            double approvalLimit,
            LeaseReservationStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.amount = amount;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public double getAmount() {
        return amount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public LeaseReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseReservationStatus status) {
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

    public boolean canMoveTo(LeaseReservationStatus next) {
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
                return next == LeaseReservationStatus.PUBLISHED || next == LeaseReservationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LeaseReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveVolume() {
        return Math.round((double) endsAt * approvalLimit * 100.0) / 100.0;
    }

    public LeaseReservation copy() {
        return new LeaseReservation(code, name, discount, amount, endsAt, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
