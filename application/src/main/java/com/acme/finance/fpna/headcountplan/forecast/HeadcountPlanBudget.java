package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;

/** A headcount plan budget. Its code is unique within a tenant. */
public final class HeadcountPlanBudget {
    private final String code;
    private String name;
    private double taxRate;
    private int batchSize;
    private final boolean pinned;
    private final boolean approved;
    private HeadcountPlanBudgetStatus status;

    public HeadcountPlanBudget(
            String code,
            String name,
            double taxRate,
            int batchSize,
            boolean pinned,
            boolean approved,
            HeadcountPlanBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.batchSize = batchSize;
        this.pinned = pinned;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isApproved() {
        return approved;
    }

    public HeadcountPlanBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanBudgetStatus status) {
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

    public boolean canMoveTo(HeadcountPlanBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == HeadcountPlanBudgetStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == HeadcountPlanBudgetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) batchSize - taxRate) * 100.0) / 100.0;
    }

    public HeadcountPlanBudget copy() {
        return new HeadcountPlanBudget(code, name, taxRate, batchSize, pinned, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
