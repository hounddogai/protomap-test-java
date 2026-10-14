package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.text.Text;

/** A limit breach batch. Its code is unique within a tenant. */
public final class LimitBreachBatch {
    private String code;
    private String name;
    private double exposure;
    private final double budget;
    private final int valueDate;
    private LimitBreachBatchStatus status;

    public LimitBreachBatch(
            String code,
            String name,
            double exposure,
            double budget,
            int valueDate,
            LimitBreachBatchStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.budget = budget;
        this.valueDate = valueDate;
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

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getBudget() {
        return budget;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LimitBreachBatchStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachBatchStatus status) {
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

    public boolean canMoveTo(LimitBreachBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LimitBreachBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "limit breach batch", code);
    }

    public double adjustedTotal() {
        return Math.round((exposure + budget) * 100.0) / 100.0;
    }

    public LimitBreachBatch copy() {
        return new LimitBreachBatch(code, name, exposure, budget, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
