package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive template estimate and its current status. */
public final class AdaptiveTemplateEstimate {
    private String code;
    private String name;
    private double interestRate;
    private final boolean archived;
    private String ownerId;
    private AdaptiveTemplateEstimateStatus status;

    public AdaptiveTemplateEstimate(
            String code,
            String name,
            double interestRate,
            boolean archived,
            String ownerId,
            AdaptiveTemplateEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.archived = archived;
        this.ownerId = ownerId;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public AdaptiveTemplateEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveTemplateEstimateStatus status) {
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

    public boolean canMoveTo(AdaptiveTemplateEstimateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AdaptiveTemplateEstimateStatus.DONE;
            }
            case RUNNING -> {
                return next == AdaptiveTemplateEstimateStatus.DONE;
            }
            case DONE -> {
                return next == AdaptiveTemplateEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveTemplateEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive template estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return interestRate;
    }

    public AdaptiveTemplateEstimate copy() {
        return new AdaptiveTemplateEstimate(code, name, interestRate, archived, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
