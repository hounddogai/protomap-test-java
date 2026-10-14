package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;

/** A regional variance allocation. Its code is unique within a tenant. */
public final class RegionalVarianceAllocation {
    private final String code;
    private final String title;
    private final String region;
    private final String segment;
    private final double exposure;
    private int revision;
    private final boolean visible;
    private final double minimum;
    private final String glAccount;
    private final String costCenter;
    private RegionalVarianceAllocationStatus status;

    public RegionalVarianceAllocation(
            String code,
            String title,
            String region,
            String segment,
            double exposure,
            int revision,
            boolean visible,
            double minimum,
            String glAccount,
            String costCenter,
            RegionalVarianceAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.segment = segment;
        this.exposure = exposure;
        this.revision = revision;
        this.visible = visible;
        this.minimum = minimum;
        this.glAccount = glAccount;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public String getSegment() {
        return segment;
    }

    public double getExposure() {
        return exposure;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public RegionalVarianceAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVarianceAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalVarianceAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RegionalVarianceAllocationStatus.REJECTED || next == RegionalVarianceAllocationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RegionalVarianceAllocationStatus.REJECTED || next == RegionalVarianceAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RegionalVarianceAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RegionalVarianceAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional variance allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "regional variance allocation", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) revision + minimum) * 100.0) / 100.0;
    }

    public RegionalVarianceAllocation copy() {
        return new RegionalVarianceAllocation(
                code,
                title,
                region,
                segment,
                exposure,
                revision,
                visible,
                minimum,
                glAccount,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
