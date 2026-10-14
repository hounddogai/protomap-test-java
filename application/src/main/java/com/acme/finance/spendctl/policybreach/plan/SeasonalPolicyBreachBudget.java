package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.text.Text;

/** A seasonal policy breach budget. Its code is unique within a tenant. */
public final class SeasonalPolicyBreachBudget {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private int createdAt;
    private final double margin;
    private final boolean approved;
    private final String timezone;
    private final String category;
    private SeasonalPolicyBreachBudgetStatus status;

    public SeasonalPolicyBreachBudget(
            String code,
            String label,
            int durationMinutes,
            int createdAt,
            double margin,
            boolean approved,
            String timezone,
            String category,
            SeasonalPolicyBreachBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.margin = margin;
        this.approved = approved;
        this.timezone = timezone;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public SeasonalPolicyBreachBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPolicyBreachBudgetStatus status) {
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

    public boolean canMoveTo(SeasonalPolicyBreachBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SeasonalPolicyBreachBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPolicyBreachBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal policy breach budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((margin + (double) durationMinutes) * 100.0) / 100.0;
    }

    public SeasonalPolicyBreachBudget copy() {
        return new SeasonalPolicyBreachBudget(
                code,
                label,
                durationMinutes,
                createdAt,
                margin,
                approved,
                timezone,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
