package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;

/** A weighted allocation entry as the allocation team keeps it. */
public final class WeightedAllocationEntry {
    private final String code;
    private final String label;
    private final String channel;
    private final String counterparty;
    private final int valueDate;
    private final boolean active;
    private final double budget;
    private int version;
    private final int durationMinutes;
    private final String notes;
    private final int attempts;
    private WeightedAllocationEntryStatus status;

    public WeightedAllocationEntry(
            String code,
            String label,
            String channel,
            String counterparty,
            int valueDate,
            boolean active,
            double budget,
            int version,
            int durationMinutes,
            String notes,
            int attempts,
            WeightedAllocationEntryStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.counterparty = counterparty;
        this.valueDate = valueDate;
        this.active = active;
        this.budget = budget;
        this.version = version;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public WeightedAllocationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAllocationEntryStatus status) {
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

    public boolean canMoveTo(WeightedAllocationEntryStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedAllocationEntryStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == WeightedAllocationEntryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAllocationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted allocation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted allocation entry", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) durationMinutes + (double) attempts) * 100.0) / 100.0;
    }

    public WeightedAllocationEntry copy() {
        return new WeightedAllocationEntry(
                code,
                label,
                channel,
                counterparty,
                valueDate,
                active,
                budget,
                version,
                durationMinutes,
                notes,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
