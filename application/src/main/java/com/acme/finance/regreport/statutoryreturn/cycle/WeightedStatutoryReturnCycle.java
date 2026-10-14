package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;

/** One weighted statutory return cycle, with what the planners need to act on it. */
public final class WeightedStatutoryReturnCycle {
    private String code;
    private String label;
    private int version;
    private final double amount;
    private final int valueDate;
    private final String name;
    private int attempts;
    private final int limit;
    private final String currency;
    private WeightedStatutoryReturnCycleStatus status;

    public WeightedStatutoryReturnCycle(
            String code,
            String label,
            int version,
            double amount,
            int valueDate,
            String name,
            int attempts,
            int limit,
            String currency,
            WeightedStatutoryReturnCycleStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.amount = amount;
        this.valueDate = valueDate;
        this.name = name;
        this.attempts = attempts;
        this.limit = limit;
        this.currency = currency;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getAmount() {
        return amount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getLimit() {
        return limit;
    }

    public String getCurrency() {
        return currency;
    }

    public WeightedStatutoryReturnCycleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedStatutoryReturnCycleStatus status) {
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

    public boolean canMoveTo(WeightedStatutoryReturnCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedStatutoryReturnCycleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == WeightedStatutoryReturnCycleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedStatutoryReturnCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted statutory return cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round((amount + (double) limit) * 100.0) / 100.0;
    }

    public WeightedStatutoryReturnCycle copy() {
        return new WeightedStatutoryReturnCycle(
                code,
                label,
                version,
                amount,
                valueDate,
                name,
                attempts,
                limit,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
