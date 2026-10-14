package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.text.Text;

/** One lenient covenant baseline, with what the planners need to act on it. */
public final class LenientCovenantBaseline {
    private final String code;
    private final String name;
    private final String channel;
    private final boolean approved;
    private final String description;
    private final String ownerId;
    private final double threshold;
    private final String timezone;
    private final String externalRef;
    private final boolean visible;
    private final double budget;
    private LenientCovenantBaselineStatus status;

    public LenientCovenantBaseline(
            String code,
            String name,
            String channel,
            boolean approved,
            String description,
            String ownerId,
            double threshold,
            String timezone,
            String externalRef,
            boolean visible,
            double budget,
            LenientCovenantBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.approved = approved;
        this.description = description;
        this.ownerId = ownerId;
        this.threshold = threshold;
        this.timezone = timezone;
        this.externalRef = externalRef;
        this.visible = visible;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getBudget() {
        return budget;
    }

    public LenientCovenantBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCovenantBaselineStatus status) {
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

    public boolean canMoveTo(LenientCovenantBaselineStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientCovenantBaselineStatus.QUEUED || next == LenientCovenantBaselineStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LenientCovenantBaselineStatus.DONE || next == LenientCovenantBaselineStatus.FAILED;
            }
            case DONE -> {
                return next == LenientCovenantBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientCovenantBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient covenant baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient covenant baseline", code);
    }

    public double effectiveVolume() {
        return Math.round(threshold * budget * 100.0) / 100.0;
    }

    public LenientCovenantBaseline copy() {
        return new LenientCovenantBaseline(
                code,
                name,
                channel,
                approved,
                description,
                ownerId,
                threshold,
                timezone,
                externalRef,
                visible,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
