package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a legacy receipt reservation and its current status. */
public final class LegacyReceiptReservation {
    private final String code;
    private final String label;
    private final String ledgerCode;
    private final double budget;
    private final double cost;
    private LegacyReceiptReservationStatus status;

    public LegacyReceiptReservation(
            String code,
            String label,
            String ledgerCode,
            double budget,
            double cost,
            LegacyReceiptReservationStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.budget = budget;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getBudget() {
        return budget;
    }

    public double getCost() {
        return cost;
    }

    public LegacyReceiptReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyReceiptReservationStatus status) {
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

    public boolean canMoveTo(LegacyReceiptReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyReceiptReservationStatus.REVOKED || next == LegacyReceiptReservationStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyReceiptReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy receipt reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedVolume() {
        return Math.round((cost + budget) * 100.0) / 100.0;
    }

    public LegacyReceiptReservation copy() {
        return new LegacyReceiptReservation(code, label, ledgerCode, budget, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
