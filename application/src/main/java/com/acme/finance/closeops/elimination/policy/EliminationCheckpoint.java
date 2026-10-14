package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;

/** A elimination checkpoint as the elimination team keeps it. */
public final class EliminationCheckpoint {
    private String code;
    private final String title;
    private int windowDays;
    private String costCenter;
    private double principal;
    private final String reviewer;
    private final String ownerId;
    private final int bookingDate;
    private final double amount;
    private EliminationCheckpointStatus status;

    public EliminationCheckpoint(
            String code,
            String title,
            int windowDays,
            String costCenter,
            double principal,
            String reviewer,
            String ownerId,
            int bookingDate,
            double amount,
            EliminationCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
        this.principal = principal;
        this.reviewer = reviewer;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.amount = amount;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getAmount() {
        return amount;
    }

    public EliminationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationCheckpointStatus status) {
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

    public boolean canMoveTo(EliminationCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == EliminationCheckpointStatus.RESOLVED || next == EliminationCheckpointStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == EliminationCheckpointStatus.REOPENED || next == EliminationCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(EliminationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round(amount * (double) windowDays * 100.0) / 100.0;
    }

    public EliminationCheckpoint copy() {
        return new EliminationCheckpoint(
                code,
                title,
                windowDays,
                costCenter,
                principal,
                reviewer,
                ownerId,
                bookingDate,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
