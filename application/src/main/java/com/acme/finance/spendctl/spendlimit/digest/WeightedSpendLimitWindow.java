package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;

/** One weighted spend limit window, with what the planners need to act on it. */
public final class WeightedSpendLimitWindow {
    private String code;
    private final String label;
    private String ledgerCode;
    private int expiresAt;
    private final String notes;
    private WeightedSpendLimitWindowStatus status;

    public WeightedSpendLimitWindow(
            String code,
            String label,
            String ledgerCode,
            int expiresAt,
            String notes,
            WeightedSpendLimitWindowStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.expiresAt = expiresAt;
        this.notes = notes;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getNotes() {
        return notes;
    }

    public WeightedSpendLimitWindowStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSpendLimitWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedSpendLimitWindowStatus next) {
        switch (status) {
            case IDLE -> {
                return next == WeightedSpendLimitWindowStatus.READY || next == WeightedSpendLimitWindowStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == WeightedSpendLimitWindowStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedSpendLimitWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted spend limit window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted spend limit window", code);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public WeightedSpendLimitWindow copy() {
        return new WeightedSpendLimitWindow(code, label, ledgerCode, expiresAt, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
