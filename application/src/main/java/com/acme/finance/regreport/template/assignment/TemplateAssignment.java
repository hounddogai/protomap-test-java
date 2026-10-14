package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;

/** A template assignment. Its code is unique within a tenant. */
public final class TemplateAssignment {
    private String code;
    private final String name;
    private double floorValue;
    private double weight;
    private final int attempts;
    private final int graceDays;
    private String locale;
    private final double margin;
    private TemplateAssignmentStatus status;

    public TemplateAssignment(
            String code,
            String name,
            double floorValue,
            double weight,
            int attempts,
            int graceDays,
            String locale,
            double margin,
            TemplateAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.weight = weight;
        this.attempts = attempts;
        this.graceDays = graceDays;
        this.locale = locale;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getMargin() {
        return margin;
    }

    public TemplateAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateAssignmentStatus status) {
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

    public boolean canMoveTo(TemplateAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == TemplateAssignmentStatus.RESOLVED || next == TemplateAssignmentStatus.REOPENED;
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

    public void moveTo(TemplateAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "template assignment", code);
    }

    public double effectiveLoad() {
        return Math.round((floorValue + (double) graceDays) * 100.0) / 100.0;
    }

    public TemplateAssignment copy() {
        return new TemplateAssignment(code, name, floorValue, weight, attempts, graceDays, locale, margin, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
