package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;

/** A sweep budget as the sweep team keeps it. */
public final class SweepBudget {
    private String code;
    private final String name;
    private final double amount;
    private String source;
    private final String category;
    private final int batchSize;
    private final double floorValue;
    private final boolean pinned;
    private double taxRate;
    private SweepBudgetStatus status;

    public SweepBudget(
            String code,
            String name,
            double amount,
            String source,
            String category,
            int batchSize,
            double floorValue,
            boolean pinned,
            double taxRate,
            SweepBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.source = source;
        this.category = category;
        this.batchSize = batchSize;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.taxRate = taxRate;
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

    public double getAmount() {
        return amount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCategory() {
        return category;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public SweepBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(SweepBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == SweepBudgetStatus.REVOKED || next == SweepBudgetStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) batchSize * amount * 100.0) / 100.0;
    }

    public SweepBudget copy() {
        return new SweepBudget(code, name, amount, source, category, batchSize, floorValue, pinned, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
