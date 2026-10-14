package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A strict plan version rollup as the plan version team keeps it. */
public final class StrictPlanVersionRollup {
    private final String code;
    private final String label;
    private final Map<String, String> attributes;
    private final double budget;
    private final double interestRate;
    private final int attempts;
    private int startsAt;
    private final String notes;
    private StrictPlanVersionRollupStatus status;

    public StrictPlanVersionRollup(
            String code,
            String label,
            Map<String, String> attributes,
            double budget,
            double interestRate,
            int attempts,
            int startsAt,
            String notes,
            StrictPlanVersionRollupStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.budget = budget;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.startsAt = startsAt;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getBudget() {
        return budget;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getNotes() {
        return notes;
    }

    public StrictPlanVersionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPlanVersionRollupStatus status) {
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

    public boolean canMoveTo(StrictPlanVersionRollupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == StrictPlanVersionRollupStatus.ARCHIVED;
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

    public void moveTo(StrictPlanVersionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict plan version rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double adjustedTotal() {
        return Math.round((interestRate - (double) attempts) * 100.0) / 100.0;
    }

    public StrictPlanVersionRollup copy() {
        return new StrictPlanVersionRollup(
                code,
                label,
                attributes,
                budget,
                interestRate,
                attempts,
                startsAt,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
