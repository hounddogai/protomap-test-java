package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.text.Text;

/** One manual plan version budget, with what the planners need to act on it. */
public final class ManualPlanVersionBudget {
    private final String code;
    private final String title;
    private final boolean visible;
    private final String region;
    private final String entityCode;
    private final String notes;
    private int createdAt;
    private ManualPlanVersionBudgetStatus status;

    public ManualPlanVersionBudget(
            String code,
            String title,
            boolean visible,
            String region,
            String entityCode,
            String notes,
            int createdAt,
            ManualPlanVersionBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.region = region;
        this.entityCode = entityCode;
        this.notes = notes;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getRegion() {
        return region;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getNotes() {
        return notes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public ManualPlanVersionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPlanVersionBudgetStatus status) {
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

    public boolean canMoveTo(ManualPlanVersionBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ManualPlanVersionBudgetStatus.REJECTED || next == ManualPlanVersionBudgetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ManualPlanVersionBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualPlanVersionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual plan version budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public ManualPlanVersionBudget copy() {
        return new ManualPlanVersionBudget(code, title, visible, region, entityCode, notes, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
