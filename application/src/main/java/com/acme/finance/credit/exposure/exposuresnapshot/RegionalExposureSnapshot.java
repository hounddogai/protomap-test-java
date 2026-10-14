package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;

/** A regional exposure snapshot. Its code is unique within a tenant. */
public final class RegionalExposureSnapshot {
    private String code;
    private String label;
    private final double exposure;
    private final String reviewer;
    private double minimum;
    private RegionalExposureSnapshotStatus status;

    public RegionalExposureSnapshot(
            String code,
            String label,
            double exposure,
            String reviewer,
            double minimum,
            RegionalExposureSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.reviewer = reviewer;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public RegionalExposureSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalExposureSnapshotStatus status) {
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

    public boolean canMoveTo(RegionalExposureSnapshotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalExposureSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional exposure snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round(exposure * minimum * 100.0) / 100.0;
    }

    public RegionalExposureSnapshot copy() {
        return new RegionalExposureSnapshot(code, label, exposure, reviewer, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
