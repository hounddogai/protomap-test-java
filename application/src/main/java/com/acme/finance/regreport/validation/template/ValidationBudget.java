package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;

/** A validation budget. Its code is unique within a tenant. */
public final class ValidationBudget {
    private final String code;
    private final String label;
    private double score;
    private String phone;
    private final int graceDays;
    private String unit;
    private final double budget;
    private ValidationBudgetStatus status;

    public ValidationBudget(
            String code,
            String label,
            double score,
            String phone,
            int graceDays,
            String unit,
            double budget,
            ValidationBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.phone = phone;
        this.graceDays = graceDays;
        this.unit = unit;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getBudget() {
        return budget;
    }

    public ValidationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationBudgetStatus status) {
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

    public boolean canMoveTo(ValidationBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ValidationBudgetStatus.DONE;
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

    public void moveTo(ValidationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedVolume() {
        return Math.round((budget - score) * 100.0) / 100.0;
    }

    public ValidationBudget copy() {
        return new ValidationBudget(code, label, score, phone, graceDays, unit, budget, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
