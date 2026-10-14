package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;

/** A right of use schedule as the right of use team keeps it. */
public final class RightOfUseSchedule {
    private final String code;
    private final String name;
    private final double budget;
    private final double cost;
    private final int retries;
    private final String ledgerCode;
    private final String counterparty;
    private final int quantity;
    private final String fiscalPeriod;
    private final double fxRate;
    private RightOfUseScheduleStatus status;

    public RightOfUseSchedule(
            String code,
            String name,
            double budget,
            double cost,
            int retries,
            String ledgerCode,
            String counterparty,
            int quantity,
            String fiscalPeriod,
            double fxRate,
            RightOfUseScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.cost = cost;
        this.retries = retries;
        this.ledgerCode = ledgerCode;
        this.counterparty = counterparty;
        this.quantity = quantity;
        this.fiscalPeriod = fiscalPeriod;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public double getCost() {
        return cost;
    }

    public int getRetries() {
        return retries;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RightOfUseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseScheduleStatus status) {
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

    public boolean canMoveTo(RightOfUseScheduleStatus next) {
        switch (status) {
            case NEW -> {
                return next == RightOfUseScheduleStatus.DONE;
            }
            case QUEUED -> {
                return next == RightOfUseScheduleStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == RightOfUseScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((double) quantity * cost * 100.0) / 100.0;
    }

    public RightOfUseSchedule copy() {
        return new RightOfUseSchedule(
                code,
                name,
                budget,
                cost,
                retries,
                ledgerCode,
                counterparty,
                quantity,
                fiscalPeriod,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
