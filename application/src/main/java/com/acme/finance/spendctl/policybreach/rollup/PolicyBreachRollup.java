package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a policy breach rollup and its current status. */
public final class PolicyBreachRollup {
    private final String code;
    private final String label;
    private int createdAt;
    private final double minimum;
    private final int endsAt;
    private final Map<String, String> attributes;
    private final String fiscalPeriod;
    private final int graceDays;
    private final boolean pinned;
    private final double exposure;
    private PolicyBreachRollupStatus status;

    public PolicyBreachRollup(
            String code,
            String label,
            int createdAt,
            double minimum,
            int endsAt,
            Map<String, String> attributes,
            String fiscalPeriod,
            int graceDays,
            boolean pinned,
            double exposure,
            PolicyBreachRollupStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.minimum = minimum;
        this.endsAt = endsAt;
        this.attributes = attributes;
        this.fiscalPeriod = fiscalPeriod;
        this.graceDays = graceDays;
        this.pinned = pinned;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getExposure() {
        return exposure;
    }

    public PolicyBreachRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachRollupStatus status) {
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

    public boolean canMoveTo(PolicyBreachRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == PolicyBreachRollupStatus.QUEUED || next == PolicyBreachRollupStatus.DONE;
            }
            case QUEUED -> {
                return next == PolicyBreachRollupStatus.DONE || next == PolicyBreachRollupStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PolicyBreachRollupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double netExposure() {
        return Math.round(((double) graceDays - minimum) * 100.0) / 100.0;
    }

    public PolicyBreachRollup copy() {
        return new PolicyBreachRollup(
                code,
                label,
                createdAt,
                minimum,
                endsAt,
                attributes,
                fiscalPeriod,
                graceDays,
                pinned,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
