package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.text.Text;

/** A adaptive pool slot as the pool team keeps it. */
public final class AdaptivePoolSlot {
    private String code;
    private String name;
    private final String label;
    private double score;
    private int quantity;
    private double budget;
    private String fiscalPeriod;
    private AdaptivePoolSlotStatus status;

    public AdaptivePoolSlot(
            String code,
            String name,
            String label,
            double score,
            int quantity,
            double budget,
            String fiscalPeriod,
            AdaptivePoolSlotStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.score = score;
        this.quantity = quantity;
        this.budget = budget;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public AdaptivePoolSlotStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePoolSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptivePoolSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == AdaptivePoolSlotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePoolSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive pool slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive pool slot", code);
    }

    public double adjustedValue() {
        return Math.round((double) quantity * score * 100.0) / 100.0;
    }

    public AdaptivePoolSlot copy() {
        return new AdaptivePoolSlot(code, name, label, score, quantity, budget, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
