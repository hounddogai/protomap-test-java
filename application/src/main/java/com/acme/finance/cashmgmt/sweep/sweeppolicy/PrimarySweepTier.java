package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One primary sweep tier, with what the planners need to act on it. */
public final class PrimarySweepTier {
    private String code;
    private String label;
    private final Map<String, String> attributes;
    private double budget;
    private final int limit;
    private PrimarySweepTierStatus status;

    public PrimarySweepTier(
            String code,
            String label,
            Map<String, String> attributes,
            double budget,
            int limit,
            PrimarySweepTierStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.budget = budget;
        this.limit = limit;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getLimit() {
        return limit;
    }

    public PrimarySweepTierStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySweepTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimarySweepTierStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PrimarySweepTierStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimarySweepTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary sweep tier %s cannot move from %s to %s", code, status, next));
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
        return Math.round(budget * (double) limit * 100.0) / 100.0;
    }

    public PrimarySweepTier copy() {
        return new PrimarySweepTier(code, label, attributes, budget, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
