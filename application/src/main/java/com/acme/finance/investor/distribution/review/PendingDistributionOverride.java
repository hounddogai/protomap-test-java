package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pending distribution override as the distribution team keeps it. */
public final class PendingDistributionOverride {
    private final String code;
    private final String name;
    private final double fxRate;
    private final int priority;
    private final List<String> tags;
    private PendingDistributionOverrideStatus status;

    public PendingDistributionOverride(
            String code,
            String name,
            double fxRate,
            int priority,
            List<String> tags,
            PendingDistributionOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.priority = priority;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getPriority() {
        return priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public PendingDistributionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDistributionOverrideStatus status) {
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

    public boolean canMoveTo(PendingDistributionOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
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
                return next == PendingDistributionOverrideStatus.ARCHIVED;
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

    public void moveTo(PendingDistributionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending distribution override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending distribution override", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round(((double) priority + fxRate) * 100.0) / 100.0;
    }

    public PendingDistributionOverride copy() {
        return new PendingDistributionOverride(code, name, fxRate, priority, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
