package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;

/** One period close ledger, with what the planners need to act on it. */
public final class PeriodCloseLedger {
    private final String code;
    private final String name;
    private int createdAt;
    private final String timezone;
    private final double ratio;
    private final int graceDays;
    private final double fxRate;
    private final int quantity;
    private PeriodCloseLedgerStatus status;

    public PeriodCloseLedger(
            String code,
            String name,
            int createdAt,
            String timezone,
            double ratio,
            int graceDays,
            double fxRate,
            int quantity,
            PeriodCloseLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.timezone = timezone;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.fxRate = fxRate;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getRatio() {
        return ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public PeriodCloseLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PeriodCloseLedgerStatus.REJECTED || next == PeriodCloseLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "period close ledger", code);
    }

    public double projectedTotal() {
        return Math.round(fxRate * ratio * 100.0) / 100.0;
    }

    public PeriodCloseLedger copy() {
        return new PeriodCloseLedger(code, name, createdAt, timezone, ratio, graceDays, fxRate, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
