package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.text.Text;

/** One validation allocation, with what the planners need to act on it. */
public final class ValidationAllocation {
    private final String code;
    private final String label;
    private double amount;
    private final double budget;
    private String locale;
    private ValidationAllocationStatus status;

    public ValidationAllocation(
            String code,
            String label,
            double amount,
            double budget,
            String locale,
            ValidationAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.budget = budget;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getBudget() {
        return budget;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public ValidationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationAllocationStatus status) {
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

    public boolean canMoveTo(ValidationAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ValidationAllocationStatus.COMPLETED || next == ValidationAllocationStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "validation allocation", code);
    }

    public double effectiveTotal() {
        return Math.round((budget + amount) * 100.0) / 100.0;
    }

    public ValidationAllocation copy() {
        return new ValidationAllocation(code, label, amount, budget, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
