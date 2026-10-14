package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;

/** A cash position checkpoint as the cash position team keeps it. */
public final class CashPositionCheckpoint {
    private String code;
    private final String label;
    private final boolean approved;
    private final double score;
    private final boolean archived;
    private double taxRate;
    private final double interestRate;
    private int bookingDate;
    private CashPositionCheckpointStatus status;

    public CashPositionCheckpoint(
            String code,
            String label,
            boolean approved,
            double score,
            boolean archived,
            double taxRate,
            double interestRate,
            int bookingDate,
            CashPositionCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.score = score;
        this.archived = archived;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public CashPositionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionCheckpointStatus status) {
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

    public boolean canMoveTo(CashPositionCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CashPositionCheckpointStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CashPositionCheckpointStatus.REOPENED || next == CashPositionCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CashPositionCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((interestRate + score) * 100.0) / 100.0;
    }

    public CashPositionCheckpoint copy() {
        return new CashPositionCheckpoint(
                code,
                label,
                approved,
                score,
                archived,
                taxRate,
                interestRate,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
