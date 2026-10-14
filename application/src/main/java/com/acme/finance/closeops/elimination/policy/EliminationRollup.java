package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;

/** A elimination rollup. Its code is unique within a tenant. */
public final class EliminationRollup {
    private final String code;
    private String name;
    private String glAccount;
    private String source;
    private final boolean visible;
    private final int capacity;
    private final int windowDays;
    private final double budget;
    private final int tenorDays;
    private EliminationRollupStatus status;

    public EliminationRollup(
            String code,
            String name,
            String glAccount,
            String source,
            boolean visible,
            int capacity,
            int windowDays,
            double budget,
            int tenorDays,
            EliminationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.source = source;
        this.visible = visible;
        this.capacity = capacity;
        this.windowDays = windowDays;
        this.budget = budget;
        this.tenorDays = tenorDays;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public EliminationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationRollupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == EliminationRollupStatus.IN_PROGRESS || next == EliminationRollupStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == EliminationRollupStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == EliminationRollupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) windowDays + (double) capacity) * 100.0) / 100.0;
    }

    public EliminationRollup copy() {
        return new EliminationRollup(
                code,
                name,
                glAccount,
                source,
                visible,
                capacity,
                windowDays,
                budget,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
