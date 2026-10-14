package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A weighted validation metric. Its code is unique within a tenant. */
public final class WeightedValidationMetric {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private int startsAt;
    private final String unit;
    private final String counterparty;
    private final int attempts;
    private final List<String> tags;
    private WeightedValidationMetricStatus status;

    public WeightedValidationMetric(
            String code,
            String name,
            String fiscalPeriod,
            int startsAt,
            String unit,
            String counterparty,
            int attempts,
            List<String> tags,
            WeightedValidationMetricStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.startsAt = startsAt;
        this.unit = unit;
        this.counterparty = counterparty;
        this.attempts = attempts;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getUnit() {
        return unit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getAttempts() {
        return attempts;
    }

    public List<String> getTags() {
        return tags;
    }

    public WeightedValidationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedValidationMetricStatus status) {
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

    public boolean canMoveTo(WeightedValidationMetricStatus next) {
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
                return next == WeightedValidationMetricStatus.REJECTED || next == WeightedValidationMetricStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == WeightedValidationMetricStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WeightedValidationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted validation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round(((double) attempts - (double) startsAt) * 100.0) / 100.0;
    }

    public WeightedValidationMetric copy() {
        return new WeightedValidationMetric(
                code,
                name,
                fiscalPeriod,
                startsAt,
                unit,
                counterparty,
                attempts,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
