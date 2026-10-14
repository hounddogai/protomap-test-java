package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.text.Text;

/** A cash position record as the cash position team keeps it. */
public final class CashPositionRecord {
    private String code;
    private final String name;
    private double ceiling;
    private final double budget;
    private final String notes;
    private final int capacity;
    private String summary;
    private CashPositionRecordStatus status;

    public CashPositionRecord(
            String code,
            String name,
            double ceiling,
            double budget,
            String notes,
            int capacity,
            String summary,
            CashPositionRecordStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.budget = budget;
        this.notes = notes;
        this.capacity = capacity;
        this.summary = summary;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getBudget() {
        return budget;
    }

    public String getNotes() {
        return notes;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public CashPositionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionRecordStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CashPositionRecordStatus.ACTIVE || next == CashPositionRecordStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position record", code);
    }

    public double netExposure() {
        return Math.round((ceiling + (double) capacity) * 100.0) / 100.0;
    }

    public CashPositionRecord copy() {
        return new CashPositionRecord(code, name, ceiling, budget, notes, capacity, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
