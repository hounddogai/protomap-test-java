package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;

/** A scheduled collateral score. Its code is unique within a tenant. */
public final class ScheduledCollateralScore {
    private final String code;
    private final String title;
    private final String unit;
    private final double weight;
    private final String category;
    private ScheduledCollateralScoreStatus status;

    public ScheduledCollateralScore(
            String code,
            String title,
            String unit,
            double weight,
            String category,
            ScheduledCollateralScoreStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.weight = weight;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public double getWeight() {
        return weight;
    }

    public String getCategory() {
        return category;
    }

    public ScheduledCollateralScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCollateralScoreStatus status) {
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

    public boolean canMoveTo(ScheduledCollateralScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScheduledCollateralScoreStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledCollateralScoreStatus.COMPLETED || next == ScheduledCollateralScoreStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledCollateralScoreStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCollateralScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled collateral score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled collateral score", code);
    }

    public double measuredValue() {
        return weight;
    }

    public ScheduledCollateralScore copy() {
        return new ScheduledCollateralScore(code, title, unit, weight, category, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
