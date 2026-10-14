package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.text.Text;

/** A validation variance. Its code is unique within a tenant. */
public final class ValidationVariance {
    private String code;
    private String label;
    private final double weight;
    private String summary;
    private int version;
    private int startsAt;
    private double fxRate;
    private final int valueDate;
    private final int priority;
    private ValidationVarianceStatus status;

    public ValidationVariance(
            String code,
            String label,
            double weight,
            String summary,
            int version,
            int startsAt,
            double fxRate,
            int valueDate,
            int priority,
            ValidationVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.summary = summary;
        this.version = version;
        this.startsAt = startsAt;
        this.fxRate = fxRate;
        this.valueDate = valueDate;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getWeight() {
        return weight;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getPriority() {
        return priority;
    }

    public ValidationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationVarianceStatus status) {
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

    public boolean canMoveTo(ValidationVarianceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ValidationVarianceStatus.DONE || next == ValidationVarianceStatus.FAILED;
            }
            case RUNNING -> {
                return next == ValidationVarianceStatus.DONE;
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

    public void moveTo(ValidationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "validation variance", code);
    }

    public double effectiveTotal() {
        return Math.round(weight * fxRate * 100.0) / 100.0;
    }

    public ValidationVariance copy() {
        return new ValidationVariance(
                code,
                label,
                weight,
                summary,
                version,
                startsAt,
                fxRate,
                valueDate,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
