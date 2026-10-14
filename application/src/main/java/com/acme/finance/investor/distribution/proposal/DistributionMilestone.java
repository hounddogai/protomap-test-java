package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.text.Text;

/** A distribution milestone. Its code is unique within a tenant. */
public final class DistributionMilestone {
    private final String code;
    private final String name;
    private int updatedAt;
    private final int bookingDate;
    private final boolean visible;
    private String entityCode;
    private DistributionMilestoneStatus status;

    public DistributionMilestone(
            String code,
            String name,
            int updatedAt,
            int bookingDate,
            boolean visible,
            String entityCode,
            DistributionMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.visible = visible;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public DistributionMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionMilestoneStatus status) {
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

    public boolean canMoveTo(DistributionMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DistributionMilestoneStatus.SCHEDULED || next == DistributionMilestoneStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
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
                return next == DistributionMilestoneStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DistributionMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) bookingDate + (double) updatedAt) * 100.0) / 100.0;
    }

    public DistributionMilestone copy() {
        return new DistributionMilestone(code, name, updatedAt, bookingDate, visible, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
