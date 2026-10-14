package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;

/** A adaptive consolidation target. Its code is unique within a tenant. */
public final class AdaptiveConsolidationTarget {
    private String code;
    private final String name;
    private String channel;
    private final String glAccount;
    private final double maximum;
    private final String unit;
    private final double principal;
    private final String ownerId;
    private final String reviewer;
    private double floorValue;
    private AdaptiveConsolidationTargetStatus status;

    public AdaptiveConsolidationTarget(
            String code,
            String name,
            String channel,
            String glAccount,
            double maximum,
            String unit,
            double principal,
            String ownerId,
            String reviewer,
            double floorValue,
            AdaptiveConsolidationTargetStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.glAccount = glAccount;
        this.maximum = maximum;
        this.unit = unit;
        this.principal = principal;
        this.ownerId = ownerId;
        this.reviewer = reviewer;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public AdaptiveConsolidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveConsolidationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveConsolidationTargetStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveConsolidationTargetStatus.COMPLETED || next == AdaptiveConsolidationTargetStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == AdaptiveConsolidationTargetStatus.IN_PROGRESS || next == AdaptiveConsolidationTargetStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AdaptiveConsolidationTargetStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveConsolidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive consolidation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((principal + floorValue) * 100.0) / 100.0;
    }

    public AdaptiveConsolidationTarget copy() {
        return new AdaptiveConsolidationTarget(
                code,
                name,
                channel,
                glAccount,
                maximum,
                unit,
                principal,
                ownerId,
                reviewer,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
