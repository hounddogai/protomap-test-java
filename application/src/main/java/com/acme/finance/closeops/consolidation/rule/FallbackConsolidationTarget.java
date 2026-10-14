package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;

/** One fallback consolidation target, with what the planners need to act on it. */
public final class FallbackConsolidationTarget {
    private String code;
    private String title;
    private final int retries;
    private int attempts;
    private final boolean pinned;
    private final String name;
    private final double threshold;
    private double budget;
    private final int durationMinutes;
    private FallbackConsolidationTargetStatus status;

    public FallbackConsolidationTarget(
            String code,
            String title,
            int retries,
            int attempts,
            boolean pinned,
            String name,
            double threshold,
            double budget,
            int durationMinutes,
            FallbackConsolidationTargetStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.attempts = attempts;
        this.pinned = pinned;
        this.name = name;
        this.threshold = threshold;
        this.budget = budget;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRetries() {
        return retries;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public FallbackConsolidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackConsolidationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackConsolidationTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FallbackConsolidationTargetStatus.REVOKED || next == FallbackConsolidationTargetStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackConsolidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback consolidation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) retries - (double) attempts) * 100.0) / 100.0;
    }

    public FallbackConsolidationTarget copy() {
        return new FallbackConsolidationTarget(
                code,
                title,
                retries,
                attempts,
                pinned,
                name,
                threshold,
                budget,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
