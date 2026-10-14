package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.text.Text;

/** A global capital call slot. Its code is unique within a tenant. */
public final class GlobalCapitalCallSlot {
    private String code;
    private final String name;
    private final int attempts;
    private String label;
    private String reviewer;
    private double fxRate;
    private int quantity;
    private final String summary;
    private final String timezone;
    private double budget;
    private GlobalCapitalCallSlotStatus status;

    public GlobalCapitalCallSlot(
            String code,
            String name,
            int attempts,
            String label,
            String reviewer,
            double fxRate,
            int quantity,
            String summary,
            String timezone,
            double budget,
            GlobalCapitalCallSlotStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.label = label;
        this.reviewer = reviewer;
        this.fxRate = fxRate;
        this.quantity = quantity;
        this.summary = summary;
        this.timezone = timezone;
        this.budget = budget;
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

    public int getAttempts() {
        return attempts;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getSummary() {
        return summary;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public GlobalCapitalCallSlotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCapitalCallSlotStatus status) {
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

    public boolean canMoveTo(GlobalCapitalCallSlotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == GlobalCapitalCallSlotStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalCapitalCallSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global capital call slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global capital call slot", code);
    }

    public double netTotal() {
        return Math.round((fxRate - budget) * 100.0) / 100.0;
    }

    public GlobalCapitalCallSlot copy() {
        return new GlobalCapitalCallSlot(
                code,
                name,
                attempts,
                label,
                reviewer,
                fxRate,
                quantity,
                summary,
                timezone,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
