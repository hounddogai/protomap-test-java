package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;

/** A regional validation target as the validation team keeps it. */
public final class RegionalValidationTarget {
    private final String code;
    private final String name;
    private final int priority;
    private final double minimum;
    private final boolean active;
    private final String locale;
    private final int durationMinutes;
    private RegionalValidationTargetStatus status;

    public RegionalValidationTarget(
            String code,
            String name,
            int priority,
            double minimum,
            boolean active,
            String locale,
            int durationMinutes,
            RegionalValidationTargetStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.minimum = minimum;
        this.active = active;
        this.locale = locale;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isActive() {
        return active;
    }

    public String getLocale() {
        return locale;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public RegionalValidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalValidationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalValidationTargetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalValidationTargetStatus.REOPENED || next == RegionalValidationTargetStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalValidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional validation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) durationMinutes - (double) priority) * 100.0) / 100.0;
    }

    public RegionalValidationTarget copy() {
        return new RegionalValidationTarget(code, name, priority, minimum, active, locale, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
