package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.text.Text;

/** The record of a rolling filing entry and its current status. */
public final class RollingFilingEntry {
    private final String code;
    private final String label;
    private int limit;
    private double amount;
    private final double exposure;
    private String name;
    private final boolean active;
    private RollingFilingEntryStatus status;

    public RollingFilingEntry(
            String code,
            String label,
            int limit,
            double amount,
            double exposure,
            String name,
            boolean active,
            RollingFilingEntryStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.amount = amount;
        this.exposure = exposure;
        this.name = name;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getExposure() {
        return exposure;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public RollingFilingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFilingEntryStatus status) {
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

    public boolean canMoveTo(RollingFilingEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RollingFilingEntryStatus.RUNNING;
            }
            case RUNNING -> {
                return next == RollingFilingEntryStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingFilingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling filing entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round(exposure * amount * 100.0) / 100.0;
    }

    public RollingFilingEntry copy() {
        return new RollingFilingEntry(code, label, limit, amount, exposure, name, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
