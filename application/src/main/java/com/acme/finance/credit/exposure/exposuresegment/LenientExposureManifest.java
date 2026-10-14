package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.text.Text;

/** One lenient exposure manifest, with what the planners need to act on it. */
public final class LenientExposureManifest {
    private final String code;
    private final String name;
    private final double exposure;
    private final double minimum;
    private final double maximum;
    private LenientExposureManifestStatus status;

    public LenientExposureManifest(
            String code,
            String name,
            double exposure,
            double minimum,
            double maximum,
            LenientExposureManifestStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.minimum = minimum;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMaximum() {
        return maximum;
    }

    public LenientExposureManifestStatus getStatus() {
        return status;
    }

    public void setStatus(LenientExposureManifestStatus status) {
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

    public boolean canMoveTo(LenientExposureManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientExposureManifestStatus.VALIDATED || next == LenientExposureManifestStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == LenientExposureManifestStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == LenientExposureManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientExposureManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient exposure manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedTotal() {
        return Math.round((exposure + maximum) * 100.0) / 100.0;
    }

    public LenientExposureManifest copy() {
        return new LenientExposureManifest(code, name, exposure, minimum, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
