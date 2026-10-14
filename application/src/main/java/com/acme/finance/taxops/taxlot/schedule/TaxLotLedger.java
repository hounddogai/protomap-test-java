package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;

/** A tax lot ledger as the tax lot team keeps it. */
public final class TaxLotLedger {
    private final String code;
    private final String label;
    private final double ratio;
    private final String notes;
    private final int attempts;
    private final int tenorDays;
    private final int quantity;
    private TaxLotLedgerStatus status;

    public TaxLotLedger(
            String code,
            String label,
            double ratio,
            String notes,
            int attempts,
            int tenorDays,
            int quantity,
            TaxLotLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.notes = notes;
        this.attempts = attempts;
        this.tenorDays = tenorDays;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public TaxLotLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotLedgerStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TaxLotLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) quantity - (double) tenorDays) * 100.0) / 100.0;
    }

    public TaxLotLedger copy() {
        return new TaxLotLedger(code, label, ratio, notes, attempts, tenorDays, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
