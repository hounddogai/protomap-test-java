package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;

/** The record of a strict plan version threshold and its current status. */
public final class StrictPlanVersionThreshold {
    private final String code;
    private final String label;
    private final String costCenter;
    private final boolean visible;
    private int revision;
    private final String region;
    private StrictPlanVersionThresholdStatus status;

    public StrictPlanVersionThreshold(
            String code,
            String label,
            String costCenter,
            boolean visible,
            int revision,
            String region,
            StrictPlanVersionThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.visible = visible;
        this.revision = revision;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getRegion() {
        return region;
    }

    public StrictPlanVersionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPlanVersionThresholdStatus status) {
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

    public boolean canMoveTo(StrictPlanVersionThresholdStatus next) {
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
                return next == StrictPlanVersionThresholdStatus.REVOKED;
            }
            case REVOKED -> {
                return next == StrictPlanVersionThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictPlanVersionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict plan version threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict plan version threshold", code);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public StrictPlanVersionThreshold copy() {
        return new StrictPlanVersionThreshold(code, label, costCenter, visible, revision, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
