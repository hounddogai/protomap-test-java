package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.text.Text;

/** A scheduled validation claim. Its code is unique within a tenant. */
public final class ScheduledValidationClaim {
    private String code;
    private final String name;
    private String externalRef;
    private final String channel;
    private final int sequence;
    private double weight;
    private final double floorValue;
    private final double budget;
    private ScheduledValidationClaimStatus status;

    public ScheduledValidationClaim(
            String code,
            String name,
            String externalRef,
            String channel,
            int sequence,
            double weight,
            double floorValue,
            double budget,
            ScheduledValidationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.channel = channel;
        this.sequence = sequence;
        this.weight = weight;
        this.floorValue = floorValue;
        this.budget = budget;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public ScheduledValidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledValidationClaimStatus status) {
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

    public boolean canMoveTo(ScheduledValidationClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledValidationClaimStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == ScheduledValidationClaimStatus.REVOKED;
            }
            case REVOKED -> {
                return next == ScheduledValidationClaimStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledValidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled validation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(floorValue * budget * 100.0) / 100.0;
    }

    public ScheduledValidationClaim copy() {
        return new ScheduledValidationClaim(
                code,
                name,
                externalRef,
                channel,
                sequence,
                weight,
                floorValue,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
