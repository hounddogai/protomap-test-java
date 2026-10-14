package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.text.Text;

/** A validation checkpoint. Its code is unique within a tenant. */
public final class ValidationCheckpoint {
    private String code;
    private String label;
    private final String currency;
    private final String region;
    private double ratio;
    private double budget;
    private final int retries;
    private ValidationCheckpointStatus status;

    public ValidationCheckpoint(
            String code,
            String label,
            String currency,
            String region,
            double ratio,
            double budget,
            int retries,
            ValidationCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.region = region;
        this.ratio = ratio;
        this.budget = budget;
        this.retries = retries;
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

    public String getCurrency() {
        return currency;
    }

    public String getRegion() {
        return region;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getRetries() {
        return retries;
    }

    public ValidationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationCheckpointStatus status) {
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

    public boolean canMoveTo(ValidationCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(ratio * budget * 100.0) / 100.0;
    }

    public ValidationCheckpoint copy() {
        return new ValidationCheckpoint(code, label, currency, region, ratio, budget, retries, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
