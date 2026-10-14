package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a limit breach adjustment and its current status. */
public final class LimitBreachAdjustment {
    private final String code;
    private final String label;
    private final String title;
    private final String timezone;
    private final String category;
    private final String name;
    private final double score;
    private LimitBreachAdjustmentStatus status;

    public LimitBreachAdjustment(
            String code,
            String label,
            String title,
            String timezone,
            String category,
            String name,
            double score,
            LimitBreachAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.timezone = timezone;
        this.category = category;
        this.name = name;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public LimitBreachAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachAdjustmentStatus status) {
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

    public boolean canMoveTo(LimitBreachAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LimitBreachAdjustmentStatus.RUNNING;
            }
            case RUNNING -> {
                return next == LimitBreachAdjustmentStatus.FAILED;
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

    public void moveTo(LimitBreachAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return score;
    }

    public LimitBreachAdjustment copy() {
        return new LimitBreachAdjustment(code, label, title, timezone, category, name, score, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
