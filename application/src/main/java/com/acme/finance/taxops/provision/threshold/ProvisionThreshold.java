package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a provision threshold and its current status. */
public final class ProvisionThreshold {
    private final String code;
    private final String name;
    private final String reviewer;
    private final String segment;
    private final String ownerId;
    private final boolean active;
    private final double ceiling;
    private ProvisionThresholdStatus status;

    public ProvisionThreshold(
            String code,
            String name,
            String reviewer,
            String segment,
            String ownerId,
            boolean active,
            double ceiling,
            ProvisionThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.segment = segment;
        this.ownerId = ownerId;
        this.active = active;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSegment() {
        return segment;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ProvisionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ProvisionThresholdStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ProvisionThresholdStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "provision threshold", code);
    }

    public double measuredValue() {
        return ceiling;
    }

    public ProvisionThreshold copy() {
        return new ProvisionThreshold(code, name, reviewer, segment, ownerId, active, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
