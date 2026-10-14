package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a billing cycle and its current status. */
public final class BillingCycle {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private String unit;
    private String entityCode;
    private final double principal;
    private double threshold;
    private final boolean active;
    private final int attempts;
    private BillingCycleStatus status;

    public BillingCycle(
            String code,
            String name,
            Map<String, String> attributes,
            String unit,
            String entityCode,
            double principal,
            double threshold,
            boolean active,
            int attempts,
            BillingCycleStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.unit = unit;
        this.entityCode = entityCode;
        this.principal = principal;
        this.threshold = threshold;
        this.active = active;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public boolean isActive() {
        return active;
    }

    public int getAttempts() {
        return attempts;
    }

    public BillingCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BillingCycleStatus status) {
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

    public boolean canMoveTo(BillingCycleStatus next) {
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
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == BillingCycleStatus.DONE || next == BillingCycleStatus.FAILED;
            }
            case DONE -> {
                return next == BillingCycleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BillingCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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

    public double effectiveExposure() {
        return Math.round(((double) attempts - threshold) * 100.0) / 100.0;
    }

    public BillingCycle copy() {
        return new BillingCycle(
                code,
                name,
                attributes,
                unit,
                entityCode,
                principal,
                threshold,
                active,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
