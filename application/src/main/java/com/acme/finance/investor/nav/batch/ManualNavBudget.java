package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;

/** A manual nav budget as the nav team keeps it. */
public final class ManualNavBudget {
    private final String code;
    private final String name;
    private final double ceiling;
    private int updatedAt;
    private final int graceDays;
    private final double budget;
    private ManualNavBudgetStatus status;

    public ManualNavBudget(
            String code,
            String name,
            double ceiling,
            int updatedAt,
            int graceDays,
            double budget,
            ManualNavBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.updatedAt = updatedAt;
        this.graceDays = graceDays;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getBudget() {
        return budget;
    }

    public ManualNavBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ManualNavBudgetStatus status) {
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

    public boolean canMoveTo(ManualNavBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualNavBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual nav budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) updatedAt + ceiling) * 100.0) / 100.0;
    }

    public ManualNavBudget copy() {
        return new ManualNavBudget(code, name, ceiling, updatedAt, graceDays, budget, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
