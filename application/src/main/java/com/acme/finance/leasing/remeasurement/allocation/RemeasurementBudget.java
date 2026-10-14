package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement budget and its current status. */
public final class RemeasurementBudget {
    private String code;
    private final String name;
    private int revision;
    private String phone;
    private int tenorDays;
    private final String description;
    private final double minimum;
    private final String notes;
    private final double maximum;
    private RemeasurementBudgetStatus status;

    public RemeasurementBudget(
            String code,
            String name,
            int revision,
            String phone,
            int tenorDays,
            String description,
            double minimum,
            String notes,
            double maximum,
            RemeasurementBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.phone = phone;
        this.tenorDays = tenorDays;
        this.description = description;
        this.minimum = minimum;
        this.notes = notes;
        this.maximum = maximum;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getDescription() {
        return description;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getNotes() {
        return notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public RemeasurementBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementBudgetStatus status) {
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

    public boolean canMoveTo(RemeasurementBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RemeasurementBudgetStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RemeasurementBudgetStatus.DRAINING || next == RemeasurementBudgetStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RemeasurementBudgetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((double) revision * minimum * 100.0) / 100.0;
    }

    public RemeasurementBudget copy() {
        return new RemeasurementBudget(
                code,
                name,
                revision,
                phone,
                tenorDays,
                description,
                minimum,
                notes,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
