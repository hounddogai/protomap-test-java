package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.text.Text;

/** The record of a global receipt reservation and its current status. */
public final class GlobalReceiptReservation {
    private String code;
    private final String label;
    private double interestRate;
    private final boolean archived;
    private int createdAt;
    private final boolean pinned;
    private final double rate;
    private final double ratio;
    private String ledgerCode;
    private GlobalReceiptReservationStatus status;

    public GlobalReceiptReservation(
            String code,
            String label,
            double interestRate,
            boolean archived,
            int createdAt,
            boolean pinned,
            double rate,
            double ratio,
            String ledgerCode,
            GlobalReceiptReservationStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.archived = archived;
        this.createdAt = createdAt;
        this.pinned = pinned;
        this.rate = rate;
        this.ratio = ratio;
        this.ledgerCode = ledgerCode;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRate() {
        return rate;
    }

    public double getRatio() {
        return ratio;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public GlobalReceiptReservationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalReceiptReservationStatus status) {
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

    public boolean canMoveTo(GlobalReceiptReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalReceiptReservationStatus.SCHEDULED || next == GlobalReceiptReservationStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == GlobalReceiptReservationStatus.IN_PROGRESS || next == GlobalReceiptReservationStatus.CANCELLED;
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
                return next == GlobalReceiptReservationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalReceiptReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global receipt reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global receipt reservation", code);
    }

    public double projectedVolume() {
        return Math.round(((double) createdAt - ratio) * 100.0) / 100.0;
    }

    public GlobalReceiptReservation copy() {
        return new GlobalReceiptReservation(
                code,
                label,
                interestRate,
                archived,
                createdAt,
                pinned,
                rate,
                ratio,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
