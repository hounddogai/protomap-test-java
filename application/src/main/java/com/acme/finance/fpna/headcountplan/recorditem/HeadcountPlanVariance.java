package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a headcount plan variance and its current status. */
public final class HeadcountPlanVariance {
    private final String code;
    private String label;
    private String source;
    private double budget;
    private final int retries;
    private final Map<String, String> attributes;
    private HeadcountPlanVarianceStatus status;

    public HeadcountPlanVariance(
            String code,
            String label,
            String source,
            double budget,
            int retries,
            Map<String, String> attributes,
            HeadcountPlanVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.budget = budget;
        this.retries = retries;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public HeadcountPlanVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanVarianceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedVolume() {
        return Math.round(((double) retries + budget) * 100.0) / 100.0;
    }

    public HeadcountPlanVariance copy() {
        return new HeadcountPlanVariance(code, label, source, budget, retries, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
