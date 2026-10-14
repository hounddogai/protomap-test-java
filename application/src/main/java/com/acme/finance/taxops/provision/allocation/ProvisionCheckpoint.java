package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;

/** One provision checkpoint, with what the planners need to act on it. */
public final class ProvisionCheckpoint {
    private final String code;
    private final String label;
    private final int attempts;
    private final double principal;
    private int startsAt;
    private final double threshold;
    private final double exposure;
    private final boolean visible;
    private final double interestRate;
    private final String title;
    private ProvisionCheckpointStatus status;

    public ProvisionCheckpoint(
            String code,
            String label,
            int attempts,
            double principal,
            int startsAt,
            double threshold,
            double exposure,
            boolean visible,
            double interestRate,
            String title,
            ProvisionCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.principal = principal;
        this.startsAt = startsAt;
        this.threshold = threshold;
        this.exposure = exposure;
        this.visible = visible;
        this.interestRate = interestRate;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getTitle() {
        return title;
    }

    public ProvisionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionCheckpointStatus status) {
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

    public boolean canMoveTo(ProvisionCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ProvisionCheckpointStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == ProvisionCheckpointStatus.PUBLISHED || next == ProvisionCheckpointStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ProvisionCheckpointStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "provision checkpoint", code);
    }

    public double adjustedTotal() {
        return Math.round(interestRate * threshold * 100.0) / 100.0;
    }

    public ProvisionCheckpoint copy() {
        return new ProvisionCheckpoint(
                code,
                label,
                attempts,
                principal,
                startsAt,
                threshold,
                exposure,
                visible,
                interestRate,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
