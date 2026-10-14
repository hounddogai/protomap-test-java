package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.text.Text;

/** One adaptive provision checkpoint, with what the planners need to act on it. */
public final class AdaptiveProvisionCheckpoint {
    private final String code;
    private final String name;
    private final double amount;
    private final String costCenter;
    private final String title;
    private AdaptiveProvisionCheckpointStatus status;

    public AdaptiveProvisionCheckpoint(
            String code,
            String name,
            double amount,
            String costCenter,
            String title,
            AdaptiveProvisionCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.costCenter = costCenter;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getTitle() {
        return title;
    }

    public AdaptiveProvisionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveProvisionCheckpointStatus status) {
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

    public boolean canMoveTo(AdaptiveProvisionCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveProvisionCheckpointStatus.VALIDATED || next == AdaptiveProvisionCheckpointStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == AdaptiveProvisionCheckpointStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveProvisionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive provision checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public AdaptiveProvisionCheckpoint copy() {
        return new AdaptiveProvisionCheckpoint(code, name, amount, costCenter, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
