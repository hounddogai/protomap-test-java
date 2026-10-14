package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.text.Text;

/** One contract cycle, with what the planners need to act on it. */
public final class ContractCycle {
    private final String code;
    private final String label;
    private final int sequence;
    private final boolean active;
    private final int windowDays;
    private final int durationMinutes;
    private final double interestRate;
    private final double budget;
    private final int priority;
    private ContractCycleStatus status;

    public ContractCycle(
            String code,
            String label,
            int sequence,
            boolean active,
            int windowDays,
            int durationMinutes,
            double interestRate,
            double budget,
            int priority,
            ContractCycleStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.active = active;
        this.windowDays = windowDays;
        this.durationMinutes = durationMinutes;
        this.interestRate = interestRate;
        this.budget = budget;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isActive() {
        return active;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getBudget() {
        return budget;
    }

    public int getPriority() {
        return priority;
    }

    public ContractCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ContractCycleStatus status) {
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

    public boolean canMoveTo(ContractCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ContractCycleStatus.STOPPED;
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
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ContractCycleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ContractCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "contract cycle", code);
    }

    public double effectiveLoad() {
        return Math.round(budget * (double) windowDays * 100.0) / 100.0;
    }

    public ContractCycle copy() {
        return new ContractCycle(
                code,
                label,
                sequence,
                active,
                windowDays,
                durationMinutes,
                interestRate,
                budget,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
