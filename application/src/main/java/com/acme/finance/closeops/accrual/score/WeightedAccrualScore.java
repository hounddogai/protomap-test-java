package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.text.Text;

/** One weighted accrual score, with what the planners need to act on it. */
public final class WeightedAccrualScore {
    private final String code;
    private final String title;
    private final boolean active;
    private final int durationMinutes;
    private final boolean visible;
    private String name;
    private final String unit;
    private final String category;
    private WeightedAccrualScoreStatus status;

    public WeightedAccrualScore(
            String code,
            String title,
            boolean active,
            int durationMinutes,
            boolean visible,
            String name,
            String unit,
            String category,
            WeightedAccrualScoreStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.visible = visible;
        this.name = name;
        this.unit = unit;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public String getCategory() {
        return category;
    }

    public WeightedAccrualScoreStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAccrualScoreStatus status) {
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

    public boolean canMoveTo(WeightedAccrualScoreStatus next) {
        switch (status) {
            case IDLE -> {
                return next == WeightedAccrualScoreStatus.DRAINING || next == WeightedAccrualScoreStatus.STOPPED;
            }
            case WARMING -> {
                return next == WeightedAccrualScoreStatus.READY || next == WeightedAccrualScoreStatus.STOPPED;
            }
            case READY -> {
                return next == WeightedAccrualScoreStatus.DRAINING;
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

    public void moveTo(WeightedAccrualScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted accrual score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public WeightedAccrualScore copy() {
        return new WeightedAccrualScore(code, title, active, durationMinutes, visible, name, unit, category, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
