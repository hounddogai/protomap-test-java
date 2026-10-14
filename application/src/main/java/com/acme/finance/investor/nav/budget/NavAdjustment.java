package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.text.Text;

/** The record of a nav adjustment and its current status. */
public final class NavAdjustment {
    private String code;
    private final String label;
    private final double cost;
    private String notes;
    private final boolean pinned;
    private String title;
    private final String fiscalPeriod;
    private NavAdjustmentStatus status;

    public NavAdjustment(
            String code,
            String label,
            double cost,
            String notes,
            boolean pinned,
            String title,
            String fiscalPeriod,
            NavAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.notes = notes;
        this.pinned = pinned;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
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

    public double getCost() {
        return cost;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public NavAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(NavAdjustmentStatus status) {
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

    public boolean canMoveTo(NavAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == NavAdjustmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(NavAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "nav adjustment", code);
    }

    public double measuredValue() {
        return cost;
    }

    public NavAdjustment copy() {
        return new NavAdjustment(code, label, cost, notes, pinned, title, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
