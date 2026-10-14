package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;

/** A collateral ledger. Its code is unique within a tenant. */
public final class CollateralLedger {
    private String code;
    private String name;
    private final boolean pinned;
    private final double budget;
    private int graceDays;
    private CollateralLedgerStatus status;

    public CollateralLedger(
            String code,
            String name,
            boolean pinned,
            double budget,
            int graceDays,
            CollateralLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.budget = budget;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public CollateralLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralLedgerStatus status) {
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

    public boolean canMoveTo(CollateralLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CollateralLedgerStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CollateralLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CollateralLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "collateral ledger", code);
    }

    public double effectiveLoad() {
        return Math.round(budget * (double) graceDays * 100.0) / 100.0;
    }

    public CollateralLedger copy() {
        return new CollateralLedger(code, name, pinned, budget, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
