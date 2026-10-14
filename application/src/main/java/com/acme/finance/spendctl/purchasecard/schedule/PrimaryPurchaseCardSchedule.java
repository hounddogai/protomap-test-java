package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.text.Text;

/** A primary purchase card schedule as the purchase card team keeps it. */
public final class PrimaryPurchaseCardSchedule {
    private final String code;
    private final String name;
    private final int retries;
    private int createdAt;
    private final String notes;
    private PrimaryPurchaseCardScheduleStatus status;

    public PrimaryPurchaseCardSchedule(
            String code,
            String name,
            int retries,
            int createdAt,
            String notes,
            PrimaryPurchaseCardScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.createdAt = createdAt;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getNotes() {
        return notes;
    }

    public PrimaryPurchaseCardScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPurchaseCardScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryPurchaseCardScheduleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PrimaryPurchaseCardScheduleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PrimaryPurchaseCardScheduleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PrimaryPurchaseCardScheduleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPurchaseCardScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary purchase card schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) createdAt - (double) retries) * 100.0) / 100.0;
    }

    public PrimaryPurchaseCardSchedule copy() {
        return new PrimaryPurchaseCardSchedule(code, name, retries, createdAt, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
